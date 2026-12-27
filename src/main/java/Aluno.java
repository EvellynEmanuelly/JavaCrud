public class Aluno {
    public static final int IDADE_MINIMA = 1;
    public static final int IDADE_MAXIMA = 120;

    private int id;
    private String nome;
    private int idade;
    private String curso;

    public Aluno() {
    }

    public Aluno(String nome, int idade, String curso) {
        setNome(nome);
        setIdade(idade);
        setCurso(curso);
    }

    public Aluno(int id, String nome, int idade, String curso) {
        this(nome, idade, curso);
        this.id = id;
    }

    static String validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " não pode ficar vazio.");
        }
        return valor.trim();
    }

    static int validarIdade(int idade) {
        if (idade < IDADE_MINIMA || idade > IDADE_MAXIMA) {
            throw new IllegalArgumentException(
                    "Idade deve estar entre " + IDADE_MINIMA + " e " + IDADE_MAXIMA + ".");
        }
        return idade;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = validarTexto(nome, "Nome");
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = validarIdade(idade);
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = validarTexto(curso, "Curso");
    }

    @Override
    public String toString() {
        return "ID: " + id +
                "\nNome: " + nome +
                "\nIdade: " + idade +
                "\nCurso: " + curso + "\n";
    }
}
