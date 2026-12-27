# Changelog

## v1.2.2 — 2026-12-27

- Retirada a faixa vermelha "SIMULADOR" do simulador e da imagem do card no portfólio; o aviso de que é um simulador continua em nota discreta no simulador e no texto do card.

## v1.2.1 — 2026-12-27

- Simulador: **lista de alunos filtrável** por nome (sem acento), idade (faixa de/até — mesmo número nos dois = idade exata) e curso (lista de cursos cadastrados), filtros combináveis com botão limpar e contador de resultados.
- Indicadores bem visíveis: total de alunos, total de cursos, alunos filtrados e cursos filtrados.

## v1.2.0 — 2026-12-27

- **Legacy:** código original da v1.0 preservado em `legacy-v1/` (fontes e README original), sem os jars duplicados, arquivos compilados, banco e configurações de IDE — binários pesados/regeneráveis, com nota explicando a ausência.
- **Simulador web** em `demo/index.html`, publicado dentro do portfólio: selo claro de simulador (o sistema real é Java + SQLite neste repositório), tabela de alunos com cadastrar/editar/excluir/buscar, validação igual à do Java (nome e curso não vazios, idade 1–120), dados salvos no aparelho com validação e alunos de exemplo fictícios.
- Card do projeto no portfólio com imagem, botão "Abrir simulador" e descrição do CRUD completo.

## v1.1.0 — 2026-12-27

Limpeza e correção da base, sem mudar a proposta do projeto (CRUD de alunos no terminal, Java + SQLite, POO e DAO).

### Limpeza
- Removidos do versionamento: jars duplicados do driver SQLite (raiz e `lib/`), arquivos compilados (`out/`), configurações do IntelliJ (`.idea/`, `.iml`) e o banco `alunos.db`.
- Adicionado `.gitignore` (build, jars, banco local e IDE).
- Build reprodutível com Maven (`pom.xml`): o driver SQLite é baixado como dependência, sem jar solto.
- Código movido para a estrutura padrão do Maven (`src/main/java`, testes em `src/test/java`).

### Correções
- Digitar letra onde o programa espera número não derruba mais a aplicação: a leitura pede o valor de novo.
- Validação de nome e curso não vazios e de idade entre 1 e 120 anos.
- Falha de conexão com o banco mostra mensagem clara e encerra, em vez de quebrar depois com `NullPointerException`.
- `buscarPorId` fecha `ResultSet`/`PreparedStatement` (try-with-resources).
- Inserir devolve o ID gerado; atualizar e deletar informam quantas linhas foram afetadas (nada de "sucesso" sem efeito).
- Listagem ordenada por nome (`ORDER BY`).
- Caminho do banco exibido ao abrir e configurável pela variável `ALUNOS_DB`.
- Na atualização, deixar a idade em branco mantém o valor atual (antes era digitar 0).

### Testes e documentação
- Testes automatizados do DAO com JUnit 5 e banco temporário (`mvn test`).
- README corrigido: URL de clone real, JDK 17+, como rodar com Maven e como rodar os testes.

## v1.0.0 — 2025-06-04

Versão original do projeto acadêmico: menu de terminal com CRUD completo de alunos em SQLite, padrão DAO, driver JDBC em jar manual e projeto no IntelliJ.
