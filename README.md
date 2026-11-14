
# Sistema de Fila de Atendimento

## Sobre o projeto

O Sistema de Fila de Atendimento foi desenvolvido como um projeto acadêmico utilizando a linguagem Java.

A aplicação tem como objetivo organizar o atendimento de clientes, permitindo adicionar, remover e consultar pessoas que estão aguardando atendimento.

## Como funciona

O sistema utiliza uma Fila Circular implementada com um array de objetos da classe Cliente.

A ordem de atendimento segue o princípio FIFO (First In, First Out), no qual o primeiro cliente que entra na fila é o primeiro a ser atendido.

A fila possui capacidade para 5 clientes.

## Funcionalidades

- Adicionar clientes à fila.
- Remover o primeiro cliente para atendimento.
- Buscar clientes por meio da senha.
- Listar os clientes que estão aguardando atendimento.
- Consultar a quantidade de clientes na fila.
- Consultar a posição de um cliente, mostrando quem está à sua frente e quem vem depois.

## Organização do projeto

O projeto está dividido em três classes principais:

- **Cliente.java:** armazena o nome e a senha de cada cliente.
- **Fila.java:** controla a entrada, a saída, a busca e a organização dos clientes.
- **Main.java:** apresenta o menu e permite a interação com o usuário.

## Tecnologias utilizadas

- Java
- IntelliJ IDEA
- Maven

## Como executar

1. Abra o projeto no IntelliJ IDEA.
2. Localize a classe Main.java.
3. Execute o método main.
4. Utilize as opções apresentadas no menu para interagir com o sistema.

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
