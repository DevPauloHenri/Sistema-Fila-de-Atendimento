package SistemaFilaAtendimento;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (java.sql.Connection conexao = Conexao.conectar()) {
            System.out.println("Conexão com MySQL realizada com sucesso!");
        } catch (java.sql.SQLException e) {
            System.out.println("Erro ao conectar: " + e.getMessage());
            return;
        }
        Scanner scanner = new Scanner(System.in);
        ClienteDAO clienteDAO = new ClienteDAO();
        int opcao;
        do {
            System.out.println("\n===== SISTEMA DE FILA DE ATENDIMENTO =====");
            System.out.println("1 - Adicionar cliente");
            System.out.println("2 - Atender próximo cliente");
            System.out.println("3 - Buscar cliente por senha");
            System.out.println("4 - Listar todos os clientes");
            System.out.println("5 - Contar clientes");
            System.out.println("6 - Consultar posição de um cliente");
            System.out.println("7 - Excluir cliente por ID");
            System.out.println("8 - Editar cliente por ID");
            System.out.println("9 - Buscar cliente por ID");
            System.out.println("0 - Sair");
            opcao = lerInt(scanner, "Escolha uma opção: ");
            switch (opcao) {
                case 1:
                    System.out.print("Nome do cliente: ");
                    String nome = scanner.nextLine().trim();
                    if (nome.isEmpty()) {
                        System.out.println("Erro: o nome não pode ficar vazio!");
                        break;
                    }
                    int senha = lerInt(scanner, "Senha: ");
                    if (senha <= 0) {
                        System.out.println("Erro: a senha deve ser maior que zero!");
                        break;
                    }
                    clienteDAO.inserir(new Cliente(nome, senha));
                    break;
                case 2:
                    Cliente atendido = clienteDAO.atenderProximo();

                    if (atendido != null) {
                        System.out.println("Cliente atendido: " + atendido.getNome());
                        System.out.println("Senha: " + atendido.getSenha());
                    }
                    break;
                case 3:
                    int senhaBusca = lerInt(scanner, "Senha a buscar: ");
                    if (senhaBusca <= 0) {
                        System.out.println("Erro: informe uma senha válida!");
                        break;
                    }
                    Cliente encontrado = clienteDAO.buscarPorSenha(senhaBusca);
                    if (encontrado != null) {
                        System.out.println("\nCliente encontrado: " + encontrado.getNome());
                        System.out.println("Senha: " + encontrado.getSenha());
                    } else {
                        System.out.println("Cliente não encontrado!");
                    }
                    break;
                case 4:
                    for (Cliente cliente : clienteDAO.listarTodos()) {
                        System.out.println("ID: " + cliente.getId());
                        System.out.println("Nome: " + cliente.getNome());
                        System.out.println("Senha: " + cliente.getSenha());
                        System.out.println("----------------------");
                    }
                    break;
                case 5:
                    System.out.println("Clientes aguardando: " + clienteDAO.contarAguardando());
                    break;
                case 6:
                    int senhaPos = lerInt(scanner, "Senha do cliente: ");
                    clienteDAO.consultarPosicao(senhaPos);
                    break;
                case 7:
                    int idExcluir = lerInt(scanner, "ID do cliente para excluir: ");
                    clienteDAO.excluirPorId(idExcluir);
                    break;
                case 8:
                    int idEditar = lerInt(scanner, "ID do cliente: ");
                    Cliente clienteEditar = clienteDAO.buscarPorId(idEditar);
                    if (clienteEditar != null) {
                        System.out.println("Nome atual: " + clienteEditar.getNome());
                        System.out.println("Senha atual: " + clienteEditar.getSenha());
                        System.out.print("Novo nome: ");
                        String novoNome = scanner.nextLine().trim();
                        int novaSenha = lerInt(scanner, "Nova senha: ");
                        if (novoNome.isEmpty() || novaSenha <= 0) {
                            System.out.println("Dados inválidos!");
                            break;
                        }
                        Cliente atualizado = new Cliente(idEditar, novoNome, novaSenha);
                        clienteDAO.atualizar(atualizado);
                    } else {
                        System.out.println("Cliente não encontrado!");
                    }
                    break;
                case 9:
                    int idBusca = lerInt(scanner, "ID do cliente: ");
                    Cliente porId = clienteDAO.buscarPorId(idBusca);
                    if (porId != null) {
                        System.out.println("\nID: " + porId.getId());
                        System.out.println("Nome: " + porId.getNome());
                        System.out.println("Senha: " + porId.getSenha());
                    } else {
                        System.out.println("Cliente não encontrado!");
                    }
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Erro: opção inválida!");
            }
        } while (opcao != 0);
        scanner.close();
    }
    private static int lerInt(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Erro: digite um número válido!");
            }
        }
    }
}