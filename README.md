# Sistema de Fila de Atendimento

## Sobre o projeto

O Sistema de Fila de Atendimento é um projeto acadêmico desenvolvido em Java, com integração ao banco de dados MySQL por meio de JDBC.

O objetivo é gerenciar clientes e seus atendimentos, permitindo cadastrar, consultar, atualizar e excluir registros, além de controlar a ordem de atendimento.

## Tecnologias utilizadas

- Java 21 ou superior (testado com JDK 25)
- MySQL 8
- JDBC
- Maven
- IntelliJ IDEA

## Funcionalidades

- Cadastrar clientes na fila.
- Listar todos os clientes cadastrados.
- Buscar clientes por senha.
- Buscar clientes por ID.
- Atualizar dados de clientes.
- Excluir clientes por ID.
- Atender o próximo cliente da fila.
- Consultar a quantidade de clientes aguardando.
- Consultar a posição de um cliente na fila.
- Limitar a fila a 5 clientes aguardando atendimento.

## Banco de dados

O sistema utiliza duas tabelas:

- **clientes:** armazena o ID, nome e senha dos clientes.
- **atendimentos:** registra os atendimentos, a data e o status.

A tabela `atendimentos` possui uma chave estrangeira que referencia a tabela `clientes`.

### Como configurar o banco de dados

1. Instale e inicie o MySQL Server.
2. Abra o MySQL Workbench.
3. Execute o script disponível no arquivo `banco.sql`.
4. Configure a variável de ambiente `DB_PASSWORD` no Windows com a senha do usuário MySQL utilizado na conexão.
5. Reinicie o IntelliJ IDEA para reconhecer a variável.

**Importante:** a senha não deve ser inserida diretamente no código-fonte ou publicada no GitHub.

## Como executar

1. Instale o JDK 21 ou superior e o MySQL 8.
2. Clone este repositório.
3. Abra a pasta do projeto no IntelliJ IDEA.
4. Aguarde o Maven carregar as dependências.
5. Certifique-se de que o MySQL está em execução e que o banco foi criado.
6. Configure a variável de ambiente `DB_PASSWORD`.
7. Execute a classe `Main.java`.

## Organização do projeto

- **Cliente.java:** representa os dados do cliente.
- **ClienteDAO.java:** realiza as operações de acesso e manipulação dos dados no banco.
- **Conexao.java:** estabelece a conexão com o MySQL.
- **Main.java:** apresenta o menu e permite a interação com o usuário.
- **banco.sql:** contém os comandos para criação das tabelas.

## Informações acadêmicas

- Instituição: UNIFACISA
- Curso: Análise e Desenvolvimento de Sistemas (ADS)
- Disciplina: Programação Orientada a Objetos
- Projeto: Sistema de Fila de Atendimento

## Integrantes do grupo

| Nome completo | Matrícula |
|---|---|
| Carlos Matheus Dutra Ximenes | 2615050037 |
| Eliandreson Sales da Silva | 2615050011 |
| Flávia Larissa Miranda Amorim | 2615050070 |
| Luiz Miguel Celestino Maciel | 2615050081 |
| Paulo Henrique Ferreira de Sousa | 2615050033 |