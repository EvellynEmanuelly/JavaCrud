import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (AlunoDAO alunoDAO = new AlunoDAO();
             Scanner scanner = new Scanner(System.in)) {
            System.out.println("Banco de dados: " + alunoDAO.getCaminhoBanco());
            executarMenu(alunoDAO, scanner);
        } catch (SQLException e) {
            System.err.println("Não foi possível abrir o banco de dados: " + e.getMessage());
            System.err.println("Confira se a pasta existe e tem permissão de escrita, "
                    + "ou defina outro caminho na variável ALUNOS_DB.");
            System.exit(1);
        }
    }

    private static void executarMenu(AlunoDAO alunoDAO, Scanner scanner) {
        int opcao;
        do {
            System.out.println("\n--- Sistema de Gerenciamento de Alunos ---");
            System.out.println("1. Inserir aluno");
            System.out.println("2. Listar todos os alunos");
            System.out.println("3. Buscar aluno por ID");
            System.out.println("4. Atualizar aluno");
            System.out.println("5. Deletar aluno");
            System.out.println("6. Sair");
            opcao = lerInteiro(scanner, "Escolha uma opção: ");

            try {
                switch (opcao) {
                    case 1 -> inserirAluno(alunoDAO, scanner);
                    case 2 -> listarAlunos(alunoDAO);
                    case 3 -> buscarAlunoPorId(alunoDAO, scanner);
                    case 4 -> atualizarAluno(alunoDAO, scanner);
                    case 5 -> deletarAluno(alunoDAO, scanner);
                    case 6 -> System.out.println("Saindo do sistema...");
                    default -> System.out.println("Opção inválida! Digite um número de 1 a 6.");
                }
            } catch (SQLException e) {
                System.err.println("Erro no banco de dados: " + e.getMessage());
            }
        } while (opcao != 6);
    }

    /** Lê um inteiro sem derrubar o programa se digitarem letra. */
    static int lerInteiro(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String linha = scanner.nextLine().trim();
            try {
                return Integer.parseInt(linha);
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido: digite um número inteiro.");
            }
        }
    }

    static String lerTextoObrigatorio(Scanner scanner, String mensagem, String campo) {
        while (true) {
            System.out.print(mensagem);
            String valor = scanner.nextLine().trim();
            if (!valor.isEmpty()) {
                return valor;
            }
            System.out.println(campo + " não pode ficar vazio.");
        }
    }

    static int lerIdade(Scanner scanner, String mensagem) {
        while (true) {
            int idade = lerInteiro(scanner, mensagem);
            try {
                return Aluno.validarIdade(idade);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static void inserirAluno(AlunoDAO alunoDAO, Scanner scanner) throws SQLException {
        System.out.println("\n--- Inserir Novo Aluno ---");
        String nome = lerTextoObrigatorio(scanner, "Nome: ", "Nome");
        int idade = lerIdade(scanner, "Idade: ");
        String curso = lerTextoObrigatorio(scanner, "Curso: ", "Curso");

        int id = alunoDAO.inserir(new Aluno(nome, idade, curso));
        System.out.println("Aluno inserido com sucesso! ID gerado: " + id);
    }

    private static void listarAlunos(AlunoDAO alunoDAO) throws SQLException {
        System.out.println("\n--- Lista de Alunos ---");
        List<Aluno> alunos = alunoDAO.listarTodos();
        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
        } else {
            for (Aluno aluno : alunos) {
                System.out.println(aluno);
            }
        }
    }

    private static void buscarAlunoPorId(AlunoDAO alunoDAO, Scanner scanner) throws SQLException {
        System.out.println("\n--- Buscar Aluno por ID ---");
        int id = lerInteiro(scanner, "Digite o ID do aluno: ");
        Aluno aluno = alunoDAO.buscarPorId(id);
        if (aluno != null) {
            System.out.println("\nAluno encontrado:");
            System.out.println(aluno);
        } else {
            System.out.println("Aluno não encontrado com o ID " + id);
        }
    }

    private static void atualizarAluno(AlunoDAO alunoDAO, Scanner scanner) throws SQLException {
        System.out.println("\n--- Atualizar Aluno ---");
        int id = lerInteiro(scanner, "Digite o ID do aluno a ser atualizado: ");
        Aluno aluno = alunoDAO.buscarPorId(id);
        if (aluno == null) {
            System.out.println("Aluno não encontrado com o ID " + id);
            return;
        }

        System.out.println("\nDados atuais do aluno:");
        System.out.println(aluno);

        System.out.print("Novo nome (deixe em branco para manter): ");
        String nome = scanner.nextLine().trim();
        if (!nome.isEmpty()) {
            aluno.setNome(nome);
        }

        while (true) {
            System.out.print("Nova idade (deixe em branco para manter): ");
            String idadeTexto = scanner.nextLine().trim();
            if (idadeTexto.isEmpty()) {
                break;
            }
            try {
                aluno.setIdade(Integer.parseInt(idadeTexto));
                break;
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido: digite um número inteiro ou deixe em branco.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        System.out.print("Novo curso (deixe em branco para manter): ");
        String curso = scanner.nextLine().trim();
        if (!curso.isEmpty()) {
            aluno.setCurso(curso);
        }

        int afetados = alunoDAO.atualizar(aluno);
        System.out.println(afetados > 0
                ? "Aluno atualizado com sucesso!"
                : "Nenhum aluno foi atualizado (ID " + id + " não existe mais).");
    }

    private static void deletarAluno(AlunoDAO alunoDAO, Scanner scanner) throws SQLException {
        System.out.println("\n--- Deletar Aluno ---");
        int id = lerInteiro(scanner, "Digite o ID do aluno a ser deletado: ");
        Aluno aluno = alunoDAO.buscarPorId(id);
        if (aluno == null) {
            System.out.println("Aluno não encontrado com o ID " + id);
            return;
        }

        System.out.println("\nDados do aluno a ser deletado:");
        System.out.println(aluno);
        System.out.print("Tem certeza que deseja deletar este aluno? (S/N): ");
        String confirmacao = scanner.nextLine().trim();
        if (confirmacao.equalsIgnoreCase("S")) {
            int afetados = alunoDAO.deletar(id);
            System.out.println(afetados > 0
                    ? "Aluno deletado com sucesso!"
                    : "Nenhum aluno foi deletado (ID " + id + " não existe mais).");
        } else {
            System.out.println("Operação cancelada.");
        }
    }
}
