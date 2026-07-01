package com.pokemonsimulator.dao;

import com.pokemonsimulator.model.Ataque;
import com.pokemonsimulator.model.TipoPokemon;
import com.pokemonsimulator.util.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AtaqueDAOImpl implements AtaqueDAO {

    private final ConnectionFactory connectionFactory = ConnectionFactory.getInstance();

    @Override
    public List<Ataque> listarTodos() throws SQLException {
        String sql = "SELECT * FROM ataque ORDER BY nome";
        List<Ataque> ataques = new ArrayList<>();

        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                ataques.add(mapearAtaque(rs));
            }
        }
        return ataques;
    }

    @Override
    public List<Ataque> listarPorTipo(TipoPokemon tipo) throws SQLException {
        String sql = "SELECT * FROM ataque WHERE tipo = ? ORDER BY nome";
        List<Ataque> ataques = new ArrayList<>();

        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, tipo.name());
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                ataques.add(mapearAtaque(rs));
            }
        }
        return ataques;
    }

    @Override
    public List<Ataque> listarCompativeis(TipoPokemon tipoPokemon) throws SQLException {
        // Busca ataques do tipo do Pokemon + NORMAL
        String sql = "SELECT * FROM ataque WHERE tipo = ? OR tipo = 'NORMAL' ORDER BY nome";
        List<Ataque> ataques = new ArrayList<>();

        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, tipoPokemon.name());
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                ataques.add(mapearAtaque(rs));
            }
        }
        return ataques;
    }

    @Override
    public Ataque buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM ataque WHERE id = ?";

        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapearAtaque(rs);
            }
        }
        return null;
    }

    @Override
    public List<Ataque> buscarPorPokemonId(int pokemonId) throws SQLException {
        String sql = "SELECT a.* FROM ataque a " +
                     "JOIN pokemon_ataque pa ON pa.ataque_id = a.id " +
                     "WHERE pa.pokemon_id = ? ORDER BY a.nome";
        List<Ataque> ataques = new ArrayList<>();

        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, pokemonId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                ataques.add(mapearAtaque(rs));
            }
        }
        return ataques;
    }

    @Override
    public void salvarAtaquesDoPokemon(int pokemonId, List<Integer> ataqueIds) throws SQLException {
        String sql = "INSERT INTO pokemon_ataque (pokemon_id, ataque_id) VALUES (?, ?)";

        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            for (Integer ataqueId : ataqueIds) {
                stmt.setInt(1, pokemonId);
                stmt.setInt(2, ataqueId);
                stmt.addBatch();
            }
            stmt.executeBatch();
        }
    }

    @Override
    public void excluirAtaquesDoPokemon(int pokemonId) throws SQLException {
        String sql = "DELETE FROM pokemon_ataque WHERE pokemon_id = ?";

        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, pokemonId);
            stmt.executeUpdate();
        }
    }

    private Ataque mapearAtaque(ResultSet rs) throws SQLException {
        // O banco está em portugues, entao usa valueOf direto
        TipoPokemon tipo = TipoPokemon.valueOf(rs.getString("tipo"));

        // Construtor sem id - id é setado depois via setId()
        Ataque a = new Ataque(
            rs.getString("nome"),
            rs.getInt("poder"),
            tipo,
            rs.getInt("precisao"),
            rs.getInt("pp"),
            rs.getString("categoria")
        );
        a.setId(rs.getInt("id"));

        return a;
    }
}
