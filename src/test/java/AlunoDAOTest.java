import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AlunoDAOTest {

    @TempDir
    Path pastaTemporaria;

    private AlunoDAO dao;

    @BeforeEach
    void abrirBanco() throws SQLException {
        dao = new AlunoDAO(pastaTemporaria.resolve("teste.db"));
    }

    @AfterEach
    void fecharBanco() throws SQLException {
        dao.close();
    }

    @Test
    void inserirDevolveIdGeradoEBuscaEncontra() throws SQLException {
        int id = dao.inserir(new Aluno("Ana", 20, "Computação"));
        assertTrue(id > 0);

        Aluno encontrado = dao.buscarPorId(id);
        assertNotNull(encontrado);
        assertEquals("Ana", encontrado.getNome());
        assertEquals(20, encontrado.getIdade());
        assertEquals("Computação", encontrado.getCurso());
    }

    @Test
    void listarVemOrdenadoPorNome() throws SQLException {
        dao.inserir(new Aluno("Carlos", 22, "Direito"));
        dao.inserir(new Aluno("ana", 20, "Computação"));
        dao.inserir(new Aluno("Bruno", 21, "Medicina"));

        List<Aluno> alunos = dao.listarTodos();
        assertEquals(List.of("ana", "Bruno", "Carlos"),
                alunos.stream().map(Aluno::getNome).toList());
    }

    @Test
    void atualizarEDeletarInformamLinhasAfetadas() throws SQLException {
        int id = dao.inserir(new Aluno("Ana", 20, "Computação"));

        assertEquals(1, dao.atualizar(new Aluno(id, "Ana Maria", 21, "Dados")));
        assertEquals("Ana Maria", dao.buscarPorId(id).getNome());
        assertEquals(0, dao.atualizar(new Aluno(9999, "Fantasma", 30, "Nada")));

        assertEquals(1, dao.deletar(id));
        assertNull(dao.buscarPorId(id));
        assertEquals(0, dao.deletar(id));
    }

    @Test
    void buscarIdInexistenteDevolveNull() throws SQLException {
        assertNull(dao.buscarPorId(12345));
    }

    @Test
    void validacaoRecusaNomeVazioEIdadeAbsurda() {
        assertThrows(IllegalArgumentException.class, () -> new Aluno("  ", 20, "Computação"));
        assertThrows(IllegalArgumentException.class, () -> new Aluno("Ana", 20, ""));
        assertThrows(IllegalArgumentException.class, () -> new Aluno("Ana", -5, "Computação"));
        assertThrows(IllegalArgumentException.class, () -> new Aluno("Ana", 500, "Computação"));
    }

    @Test
    void entradaInvalidaNaoDerrubaLeitura() {
        Scanner scanner = new Scanner("abc\n\n3\n");
        assertEquals(3, Main.lerInteiro(scanner, "Opção: "));

        Scanner idades = new Scanner("vinte\n-2\n25\n");
        assertEquals(25, Main.lerIdade(idades, "Idade: "));
    }
}
