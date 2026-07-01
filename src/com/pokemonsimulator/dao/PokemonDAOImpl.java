package com.pokemonsimulator.dao;

import com.pokemonsimulator.factory.PokemonFactory;
import com.pokemonsimulator.model.Ataque;
import com.pokemonsimulator.model.Pokemon;
import com.pokemonsimulator.model.TipoPokemon;
import com.pokemonsimulator.util.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PokemonDAOImpl implements PokemonDAO {

    private final ConnectionFactory connectionFactory = ConnectionFactory.getInstance();
    private final AtaqueDAO ataqueDAO = new AtaqueDAOImpl();

    @Override
    public void salvar(Pokemon pokemon) throws SQLException {
        String sql = "INSERT INTO pokemon (nome, tipo, tipo2, hp, ataque, defesa, velocidade, pokedex_number) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, pokemon.getNome());
            stmt.setString(2, pokemon.getTipo().name());
            stmt.setString(3, pokemon.getTipo2() != null ? pokemon.getTipo2().name() : null);
            stmt.setInt(4, pokemon.getHpMaximo());
            stmt.setInt(5, pokemon.getAtaque());
            stmt.setInt(6, pokemon.getDefesa());
            stmt.setInt(7, pokemon.getVelocidade());
            stmt.setInt(8, pokemon.getPokedexNumber());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    pokemon.setId(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public Pokemon buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nome, tipo, tipo2, hp, ataque, defesa, velocidade, pokedex_number FROM pokemon WHERE id = ?";

        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearPokemon(rs);
                }
            }
        }
        return null;
    }

    @Override
    public List<Pokemon> listar() throws SQLException {
        String sql = "SELECT id, nome, tipo, tipo2, hp, ataque, defesa, velocidade, pokedex_number FROM pokemon ORDER BY pokedex_number";
        List<Pokemon> pokemons = new ArrayList<>();

        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                pokemons.add(mapearPokemon(rs));
            }
        }
        return pokemons;
    }

    public List<Pokemon> buscarPorTipo(TipoPokemon tipo) throws SQLException {
        String sql = "SELECT id, nome, tipo, tipo2, hp, ataque, defesa, velocidade, pokedex_number FROM pokemon WHERE tipo = ? OR tipo2 = ? ORDER BY pokedex_number";
        List<Pokemon> pokemons = new ArrayList<>();

        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, tipo.name());
            stmt.setString(2, tipo.name());
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                pokemons.add(mapearPokemon(rs));
            }
        }
        return pokemons;
    }

    private Pokemon mapearPokemon(ResultSet rs) throws SQLException {
        TipoPokemon tipo1 = TipoPokemon.fromEnglish(rs.getString("tipo"));
        TipoPokemon tipo2 = null;
        String tipo2Str = rs.getString("tipo2");
        if (tipo2Str != null && !tipo2Str.isEmpty()) {
            tipo2 = TipoPokemon.fromEnglish(tipo2Str);
        }

        Pokemon p = PokemonFactory.criar(
                rs.getInt("id"),
                tipo1,
                tipo2,
                rs.getString("nome"),
                rs.getInt("hp"),
                rs.getInt("hp"),
                rs.getInt("ataque"),
                rs.getInt("defesa"),
                rs.getInt("velocidade"),
                rs.getInt("pokedex_number"));

        // Carregar ataques do Pokemon
        List<Ataque> ataques = ataqueDAO.buscarPorPokemonId(p.getId());
        for (Ataque a : ataques) {
            p.adicionarAtaque(a);
        }

        return p;
    }

    @Override
    public void atualizar(Pokemon pokemon) throws SQLException {
        String sql = "UPDATE pokemon SET nome = ?, tipo = ?, tipo2 = ?, hp = ?, ataque = ?, defesa = ?, velocidade = ?, pokedex_number = ? WHERE id = ?";

        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, pokemon.getNome());
            stmt.setString(2, pokemon.getTipo().name());
            stmt.setString(3, pokemon.getTipo2() != null ? pokemon.getTipo2().name() : null);
            stmt.setInt(4, pokemon.getHpMaximo());
            stmt.setInt(5, pokemon.getAtaque());
            stmt.setInt(6, pokemon.getDefesa());
            stmt.setInt(7, pokemon.getVelocidade());
            stmt.setInt(8, pokemon.getPokedexNumber());
            stmt.setInt(9, pokemon.getId());
            stmt.executeUpdate();
        }
    }

    @Override
    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM pokemon WHERE id = ?";

        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
