package com.pokemonsimulator.dao;

import com.pokemonsimulator.model.Batalha;
import com.pokemonsimulator.util.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BatalhaDAOImpl implements BatalhaDAO {

    private final ConnectionFactory connectionFactory = ConnectionFactory.getInstance();

    @Override
    public void salvar(Batalha batalha) throws SQLException {
        String sql = "INSERT INTO batalha (treinador1_id, treinador2_id, vencedor_id, data_batalha) VALUES (?, ?, ?, ?)";
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, batalha.getTreinador1Id());
            stmt.setInt(2, batalha.getTreinador2Id());
            if (batalha.getVencedorId() != null) {
                stmt.setInt(3, batalha.getVencedorId());
            } else {
                stmt.setNull(3, Types.INTEGER);
            }
            stmt.setTimestamp(4, Timestamp.valueOf(batalha.getDataBatalha()));
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    batalha.setId(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public List<Batalha> listarTodos() throws SQLException {
        String sql = "SELECT b.*, t1.nome as treinador1_nome, t2.nome as treinador2_nome, v.nome as vencedor_nome " +
                     "FROM batalha b " +
                     "JOIN treinador t1 ON b.treinador1_id = t1.id " +
                     "JOIN treinador t2 ON b.treinador2_id = t2.id " +
                     "LEFT JOIN treinador v ON b.vencedor_id = v.id " +
                     "ORDER BY b.data_batalha DESC";
        List<Batalha> batalhas = new ArrayList<>();
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                batalhas.add(mapearBatalha(rs));
            }
        }
        return batalhas;
    }

    @Override
    public List<Batalha> listarPorTreinador(int treinadorId) throws SQLException {
        String sql = "SELECT b.*, t1.nome as treinador1_nome, t2.nome as treinador2_nome, v.nome as vencedor_nome " +
                     "FROM batalha b " +
                     "JOIN treinador t1 ON b.treinador1_id = t1.id " +
                     "JOIN treinador t2 ON b.treinador2_id = t2.id " +
                     "LEFT JOIN treinador v ON b.vencedor_id = v.id " +
                     "WHERE b.treinador1_id = ? OR b.treinador2_id = ? " +
                     "ORDER BY b.data_batalha DESC";
        List<Batalha> batalhas = new ArrayList<>();
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, treinadorId);
            stmt.setInt(2, treinadorId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    batalhas.add(mapearBatalha(rs));
                }
            }
        }
        return batalhas;
    }

    @Override
    public int contarVitorias(int treinadorId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM batalha WHERE vencedor_id = ?";
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, treinadorId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }

    @Override
    public int contarBatalhas(int treinadorId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM batalha WHERE treinador1_id = ? OR treinador2_id = ?";
        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, treinadorId);
            stmt.setInt(2, treinadorId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }

    private Batalha mapearBatalha(ResultSet rs) throws SQLException {
        Batalha b = new Batalha();
        b.setId(rs.getInt("id"));
        b.setTreinador1Id(rs.getInt("treinador1_id"));
        b.setTreinador2Id(rs.getInt("treinador2_id"));
        int vencedorId = rs.getInt("vencedor_id");
        if (!rs.wasNull()) {
            b.setVencedorId(vencedorId);
        }
        b.setDataBatalha(rs.getTimestamp("data_batalha").toLocalDateTime());
        b.setTreinador1Nome(rs.getString("treinador1_nome"));
        b.setTreinador2Nome(rs.getString("treinador2_nome"));
        b.setVencedorNome(rs.getString("vencedor_nome"));
        return b;
    }
}