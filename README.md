# JavaCrud — Gerenciamento de Alunos

Sistema de terminal em Java para gerenciar alunos, aplicando Programação Orientada a Objetos (POO) e o padrão DAO, com persistência em SQLite. CRUD completo: inserir, listar, buscar por ID, atualizar e deletar.

Projeto acadêmico desenvolvido no 5º período de Ciência da Computação (2025.1) e revisado na **v1.1.0** (limpeza da base, correções e testes) e na **v1.2.0** (versão original preservada em [`legacy-v1/`](legacy-v1/) e simulador web — veja o [CHANGELOG](CHANGELOG.md)).

## 🧠 Funcionalidades

- Inserir aluno (nome, idade e curso), devolvendo o ID gerado
- Listar todos os alunos, ordenados por nome
- Buscar aluno por ID
- Atualizar aluno (deixe um campo em branco para mantê-lo)
- Deletar aluno, com confirmação
- Validação de entrada: letra onde espera número, nome/curso vazios e idade fora da faixa (1–120) são recusados sem derrubar o programa
- Persistência em SQLite, com o caminho do banco exibido ao abrir

## 📁 Estrutura do Projeto

```
JavaCrud/
├── pom.xml                          # Build Maven (baixa o driver SQLite)
├── src/
│   ├── main/java/
│   │   ├── Aluno.java               # Classe modelo, com validação
│   │   ├── AlunoDAO.java            # Acesso ao banco (DAO)
│   │   └── Main.java                # Menu de terminal
│   └── test/java/
│       └── AlunoDAOTest.java        # Testes automatizados do DAO
├── demo/index.html                  # Simulador web (mesma validação do Java)
├── legacy-v1/                       # Código original da v1.0 preservado
├── CHANGELOG.md
└── LICENSE
```

O banco `alunos.db` é criado na primeira execução e não fica versionado no Git.

## 🛠️ Tecnologias Utilizadas

- Java 17+
- SQLite (driver JDBC baixado pelo Maven)
- Maven
- JUnit 5 (testes)

## ▶️ Como Executar

Pré-requisitos: JDK 17 ou superior e Maven.

```bash
git clone https://github.com/EvellynEmanuelly/JavaCrud.git
cd JavaCrud
mvn compile exec:java
```

Por padrão o banco fica em `alunos.db` na pasta atual (o caminho completo aparece ao abrir). Para usar outro lugar:

```bash
ALUNOS_DB=/caminho/para/alunos.db mvn compile exec:java
```

## 🌐 Simulador web

Java de terminal não roda no navegador, então o portfólio traz um **simulador** do CRUD (cadastrar, editar e excluir, com lista de alunos filtrável por nome, idade e curso, indicadores de quantidade de alunos e cursos, mesma validação do sistema em Java e dados salvos no aparelho): https://evellynemanuelly.github.io/projetos/javacrud/

Ele é uma simulação para testar o funcionamento sem instalar nada — o sistema real é este repositório, em Java + SQLite. O código do simulador fica em [`demo/index.html`](demo/index.html).

## ✅ Testes

```bash
mvn test
```

Os testes usam um banco temporário e cobrem inserir/buscar, ordenação da listagem, linhas afetadas em atualizar/deletar, validação e leitura de entrada inválida.

## ✍️ Autoria

Desenvolvido por **Evellyn Emanuelly da Silva Queiroz**
Curso: Ciência da Computação - UniFavip Wyden
Período: 5º (2025.1)

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.
