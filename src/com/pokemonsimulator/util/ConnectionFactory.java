package com.pokemonsimulator.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Singleton responsável por fornecer a conexão JDBC com o banco MySQL.
 * Ajuste URL, usuário e senha conforme seu ambiente.
 */
public class ConnectionFactory {

    private static final String URL = "jdbc:mysql://localhost:3306/pokemon_simulator?useTimezone=true&serverTimezone=UTC";
    private static final String USUARIO = "root";
    private static final String SENHA = "guga231107";

    private static ConnectionFactory instancia;

    private ConnectionFactory() {
        // construtor privado: impede instanciação externa (Singleton)
    }

    public static ConnectionFactory getInstance() {
        if (instancia == null) {
            instancia = new ConnectionFactory();
        }
        return instancia;
    }

    public Connection getConnection() throws SQLException {
        try {
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (SQLException e) {
            throw new SQLException("Falha ao conectar ao banco de dados.", e);
        }
    }

    public void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }
}
