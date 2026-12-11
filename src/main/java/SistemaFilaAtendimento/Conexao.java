package SistemaFilaAtendimento;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    private static final String URL =
            "jdbc:mysql://localhost:3306/sistema_fila_atendimento";
    private static final String USUARIO = "root";
    private static final String SENHA = System.getenv("DB_PASSWORD");
    public static Connection conectar() throws SQLException {
        if (SENHA == null || SENHA.isBlank()) {
            throw new SQLException("Variável DB_PASSWORD não configurada!");
        }
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}