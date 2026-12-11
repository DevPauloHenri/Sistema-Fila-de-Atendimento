package SistemaFilaAtendimento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    public void inserir(Cliente cliente) {
        if (filaCheia()) {
            System.out.println("Fila cheia! Limite de 5 clientes aguardando.");
            return;
        }
        String sqlCliente = "INSERT INTO clientes (nome, senha) VALUES (?, ?)";
        String sqlAtendimento = "INSERT INTO atendimentos (cliente_id, status) VALUES (?, 'AGUARDANDO')";
        try (Connection conexao = Conexao.conectar()) {
            conexao.setAutoCommit(false);
            try (PreparedStatement stmtCliente = conexao.prepareStatement(
                    sqlCliente, java.sql.Statement.RETURN_GENERATED_KEYS)) {
                stmtCliente.setString(1, cliente.getNome());
                stmtCliente.setInt(2, cliente.getSenha());
                stmtCliente.executeUpdate();
                try (ResultSet resultado = stmtCliente.getGeneratedKeys()) {
                    if (resultado.next()) {
                        int idCliente = resultado.getInt(1);
                        try (PreparedStatement stmtAtendimento =
                                     conexao.prepareStatement(sqlAtendimento)) {
                            stmtAtendimento.setInt(1, idCliente);
                            stmtAtendimento.executeUpdate();
                        }
                    } else {
                        throw new SQLException("Não foi possível obter o ID do cliente.");
                    }
                }
            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }
            conexao.commit();
            System.out.println("Cliente cadastrado e colocado na fila!");
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                System.out.println("Erro: essa senha já está cadastrada!");
            } else {
                System.out.println("Erro ao cadastrar cliente: " + e.getMessage());
            }
        }
    }

    public List<Cliente> listarTodos() {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT id, nome, senha FROM clientes";
        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {
            while (resultado.next()) {
                Cliente cliente = new Cliente(
                        resultado.getInt("id"),
                        resultado.getString("nome"),
                        resultado.getInt("senha")
                );
                clientes.add(cliente);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar: " + e.getMessage());
        }
        return clientes;
    }

    public Cliente buscarPorSenha(int senha) {
        String sql = "SELECT id, nome, senha FROM clientes WHERE senha = ?";
        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, senha);
            try (ResultSet resultado = stmt.executeQuery()) {
                if (resultado.next()) {
                    return new Cliente(
                            resultado.getInt("id"),
                            resultado.getString("nome"),
                            resultado.getInt("senha")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar: " + e.getMessage());
        }
        return null;
    }

    public Cliente buscarPorId(int id) {
        String sql = "SELECT id, nome, senha FROM clientes WHERE id = ?";
        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet resultado = stmt.executeQuery()) {
                if (resultado.next()) {
                    return new Cliente(
                            resultado.getInt("id"),
                            resultado.getString("nome"),
                            resultado.getInt("senha")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar cliente por ID: " + e.getMessage());
        }
        return null;
    }

    public Cliente atenderProximo() {
        String sqlBusca = """
            SELECT c.id, c.nome, c.senha, a.id AS atendimento_id
            FROM clientes c
            INNER JOIN atendimentos a ON c.id = a.cliente_id
            WHERE a.status = 'AGUARDANDO'
            ORDER BY a.id ASC
            LIMIT 1
            """;
        String sqlAtualiza =
                "UPDATE atendimentos SET status = 'ATENDIDO' WHERE id = ?";
        try (Connection conexao = Conexao.conectar()) {
            conexao.setAutoCommit(false);
            try (PreparedStatement busca = conexao.prepareStatement(sqlBusca);
                 ResultSet resultado = busca.executeQuery()) {
                if (!resultado.next()) {
                    conexao.rollback();
                    System.out.println("Não existem clientes aguardando!");
                    return null;
                }
                Cliente cliente = new Cliente(
                        resultado.getInt("id"),
                        resultado.getString("nome"),
                        resultado.getInt("senha")
                );
                int idAtendimento = resultado.getInt("atendimento_id");
                try (PreparedStatement atualiza =
                             conexao.prepareStatement(sqlAtualiza)) {
                    atualiza.setInt(1, idAtendimento);
                    atualiza.executeUpdate();
                }
                conexao.commit();
                return cliente;
            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }
        } catch (SQLException e) {
            System.out.println("Erro ao atender cliente: " + e.getMessage());
            return null;
        }
    }

    public void excluirPorId(int id) {
        String sqlAtendimentos = "DELETE FROM atendimentos WHERE cliente_id = ?";
        String sqlCliente = "DELETE FROM clientes WHERE id = ?";
        try (Connection conexao = Conexao.conectar()) {
            conexao.setAutoCommit(false);
            try (PreparedStatement stmtAtendimentos =
                         conexao.prepareStatement(sqlAtendimentos);
                 PreparedStatement stmtCliente =
                         conexao.prepareStatement(sqlCliente)) {
                stmtAtendimentos.setInt(1, id);
                stmtAtendimentos.executeUpdate();
                stmtCliente.setInt(1, id);
                int linhas = stmtCliente.executeUpdate();
                conexao.commit();
                if (linhas > 0) {
                    System.out.println("Cliente excluído com sucesso!");
                } else {
                    System.out.println("Cliente não encontrado!");
                }
            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }
        } catch (SQLException e) {
            System.out.println("Erro ao excluir cliente: " + e.getMessage());
        }
    }

    public int contarAguardando() {
        String sql = "SELECT COUNT(*) FROM atendimentos WHERE status = 'AGUARDANDO'";
        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {
            if (resultado.next()) {
                return resultado.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao contar clientes: " + e.getMessage());
        }
        return 0;
    }

    public void consultarPosicao(int senha) {
        String sql = """
            SELECT c.nome, c.senha
            FROM clientes c
            INNER JOIN atendimentos a ON c.id = a.cliente_id
            WHERE a.status = 'AGUARDANDO'
            ORDER BY a.id ASC
            """;
        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {
            int posicao = 1;
            Cliente anterior = null;
            while (resultado.next()) {
                Cliente atual = new Cliente(resultado.getString("nome"), resultado.getInt("senha"));
                if (atual.getSenha() == senha) {
                    System.out.println("Cliente: " + atual.getNome());
                    System.out.println("Senha: " + atual.getSenha());
                    System.out.println("Posição na fila: " + posicao);
                    if (anterior == null) {
                        System.out.println("À frente: ninguém");
                    } else {
                        System.out.println("À frente: " + anterior.getNome()
                                + " (senha " + anterior.getSenha() + ")");
                    }
                    if (resultado.next()) {
                        System.out.println("Atrás: " + resultado.getString("nome")
                                + " (senha " + resultado.getInt("senha") + ")");
                    } else {
                        System.out.println("Atrás: ninguém");
                    }
                    return;
                }
                anterior = atual;
                posicao++;
            }
            System.out.println("Cliente não encontrado na fila de espera!");
        } catch (SQLException e) {
            System.out.println("Erro ao consultar posição: " + e.getMessage());
        }
    }

    public boolean filaCheia() {
        return contarAguardando() >= 5;
    }

    public void atualizar(Cliente cliente) {
        String sql = "UPDATE clientes SET nome = ?, senha = ? WHERE id = ?";
        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, cliente.getNome());
            stmt.setInt(2, cliente.getSenha());
            stmt.setInt(3, cliente.getId());
            int linhas = stmt.executeUpdate();
            if (linhas > 0) {
                System.out.println("Cliente atualizado com sucesso!");
            } else {
                System.out.println("Cliente não encontrado!");
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                System.out.println("Erro: essa senha já está cadastrada!");
            } else {
                System.out.println("Erro ao atualizar cliente: " + e.getMessage());
            }
        }
    }
}