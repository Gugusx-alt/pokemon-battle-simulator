package com.pokemonsimulator.dao;

import com.pokemonsimulator.model.Treinador;
import com.pokemonsimulator.util.ConnectionFactory;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TreinadorDAOImpl implements TreinadorDAO {

    private final ConnectionFactory connectionFactory = ConnectionFactory.getInstance();

    @Override
    public void salvar(Treinador treinador) throws SQLException {
        String sql = "INSERT INTO treinador (nome, data_cadastro) VALUES (?, ?)";

        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, treinador.getNome());
            stmt.setTimestamp(2, Timestamp.valueOf(
                    treinador.getDataCadastro() != null ? treinador.getDataCadastro() : LocalDateTime.now()));
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    treinador.setId(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public Treinador buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nome, data_cadastro FROM treinador WHERE id = ?";

        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearTreinador(rs);
                }
            }
        }
        return null;
    }

    
    
    @Override
    public List<Treinador> listar() throws SQLException {
        String sql = "SELECT id, nome, data_cadastro FROM treinador ORDER BY nome";
        List<Treinador> treinadores = new ArrayList<>();
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Treinador t = new Treinador();
                t.setId(rs.getInt("id"));
                t.setNome(rs.getString("nome"));
                t.setDataCadastro(rs.getDate("data_cadastro").toLocalDate().atStartOfDay());
                treinadores.add(t);
            }
        }
        return treinadores;
    }

    @Override
    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM treinador WHERE id = ?";

        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    private Treinador mapearTreinador(ResultSet rs) throws SQLException {
        return new Treinador(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getTimestamp("data_cadastro").toLocalDateTime()
        );
    }
}
