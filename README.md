# Sistema de Fila de Atendimento

## Sobre o projeto

O Sistema de Fila de Atendimento é um projeto acadêmico desenvolvido em Java, com integração ao banco de dados MySQL por meio de JDBC.

O objetivo é gerenciar clientes e seus atendimentos, permitindo cadastrar, consultar, atualizar e excluir registros, além de controlar a ordem de atendimento.

## Tecnologias utilizadas

- Java 21 ou superior (testado com JDK 25)
- MySQL 8
- JDBC
- Maven
- MySQL Connector/J 8.2.0
- dotenv-java 3.2.0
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

1. Instale e inicie o MySQL Server 8.
2. Abra o MySQL Workbench.
3. Execute o script disponível no arquivo `banco.sql`.
4. Na pasta principal do projeto, crie um arquivo chamado `.env`.
5. Utilize o arquivo `.env.example` como modelo.
6. Informe a senha do usuário MySQL utilizado na conexão:

```env
DB_PASSWORD=sua_senha_do_mysql