CREATE DATABASE IF NOT EXISTS sistema_fila_atendimento;
USE sistema_fila_atendimento;
CREATE TABLE IF NOT EXISTS clientes (
                                        id INT AUTO_INCREMENT PRIMARY KEY,
                                        nome VARCHAR(100) NOT NULL,
                                        senha INT NOT NULL UNIQUE
);
CREATE TABLE IF NOT EXISTS atendimentos (
                                            id INT AUTO_INCREMENT PRIMARY KEY,
                                            cliente_id INT NOT NULL,
                                            data_atendimento DATETIME DEFAULT CURRENT_TIMESTAMP,
                                            status VARCHAR(20) NOT NULL DEFAULT 'AGUARDANDO',
                                            FOREIGN KEY (cliente_id)
                                            REFERENCES clientes(id)
);