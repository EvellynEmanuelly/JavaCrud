import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AlunoDAO implements AutoCloseable {
    private final Connection conexao;
    private final Path caminhoBanco;

    /** Banco padrão: variável de ambiente ALUNOS_DB ou alunos.db na pasta atual. */
    public AlunoDAO() throws SQLException {
        this(caminhoPadrao());
    }

    public AlunoDAO(Path caminhoBanco) throws SQLException {
        this.caminhoBanco = caminhoBanco.toAbsolutePath();
        // Se a conexão falhar, a exceção sobe com mensagem clara em vez de
        // deixar a conexão nula e quebrar depois com NullPointerException.
        this.conexao = DriverManager.getConnection("jdbc:sqlite:" + this.caminhoBanco);
        criarTabela();
    }

    static Path caminhoPadrao() {
        String configurado = System.getenv("ALUNOS_DB");
        return Path.of(configurado == null || configurado.isBlank() ? "alunos.db" : configurado);
    }

    public Path getCaminhoBanco() {
        return caminhoBanco;
    }

    private void criarTabela() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS alunos (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nome TEXT NOT NULL," +
                "idade INTEGER NOT NULL," +
                "curso TEXT NOT NULL)";
        try (Statement stmt = conexao.createStatement()) {
            stmt.execute(sql);
        }
    }

    /** Insere e devolve o ID gerado pelo banco. */
    public int inserir(Aluno aluno) throws SQLException {
        String sql = "INSERT INTO alunos(nome, idade, curso) VALUES(?, ?, ?)";
        try (PreparedStatement pstmt = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, aluno.getNome());
            pstmt.setInt(2, aluno.getIdade());
            pstmt.setString(3, aluno.getCurso());
            pstmt.executeUpdate();
            try (ResultSet chaves = pstmt.getGeneratedKeys()) {
                if (chaves.next()) {
                    int id = chaves.getInt(1);
                    aluno.setId(id);
                    return id;
                }
            }
        }
        throw new SQLException("O banco não devolveu o ID do aluno inserido.");
    }

    public List<Aluno> listarTodos() throws SQLException {
        List<Aluno> alunos = new ArrayList<>();
        String sql = "SELECT id, nome, idade, curso FROM alunos ORDER BY nome COLLATE NOCASE, id";
        try (Statement stmt = conexao.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                alunos.add(lerAluno(rs));
            }
        }
        return alunos;
    }

    public Aluno buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nome, idade, curso FROM alunos WHERE id = ?";
        try (PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next() ? lerAluno(rs) : null;
            }
        }
    }

    /** Devolve quantas linhas foram atualizadas (0 se o ID não existir). */
    public int atualizar(Aluno aluno) throws SQLException {
        String sql = "UPDATE alunos SET nome = ?, idade = ?, curso = ? WHERE id = ?";
        try (PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            pstmt.setString(1, aluno.getNome());
            pstmt.setInt(2, aluno.getIdade());
            pstmt.setString(3, aluno.getCurso());
            pstmt.setInt(4, aluno.getId());
            return pstmt.executeUpdate();
        }
    }

    /** Devolve quantas linhas foram deletadas (0 se o ID não existir). */
    public int deletar(int id) throws SQLException {
        String sql = "DELETE FROM alunos WHERE id = ?";
        try (PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate();
        }
    }

    private Aluno lerAluno(ResultSet rs) throws SQLException {
        return new Aluno(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getInt("idade"),
                rs.getString("curso"));
    }

    @Override
    public void close() throws SQLException {
        conexao.close();
    }

    public void fecharConexao() {
        try {
            close();
        } catch (SQLException e) {
            System.err.println("Erro ao fechar conexão: " + e.getMessage());
        }
    }
}
