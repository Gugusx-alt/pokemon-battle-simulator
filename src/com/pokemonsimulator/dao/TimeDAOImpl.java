package com.pokemonsimulator.dao;

import com.pokemonsimulator.factory.PokemonFactory;
import com.pokemonsimulator.model.Ataque;
import com.pokemonsimulator.model.Pokemon;
import com.pokemonsimulator.model.TipoPokemon;
import com.pokemonsimulator.model.Time;
import com.pokemonsimulator.util.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TimeDAOImpl implements TimeDAO {

    private final ConnectionFactory connectionFactory = ConnectionFactory.getInstance();
    private final AtaqueDAO ataqueDAO = new AtaqueDAOImpl();

    @Override
    public void salvar(Time time) throws SQLException {
        String sqlTime = "INSERT INTO time (treinador_id, nome_time) VALUES (?, ?)";
        String sqlTimePokemon = "INSERT INTO time_pokemon (time_id, pokemon_id, ordem) VALUES (?, ?, ?)";

        Connection conn = null;
        try {
            conn = connectionFactory.getConnection();
            conn.setAutoCommit(false);

            try (PreparedStatement stmt = conn.prepareStatement(sqlTime, Statement.RETURN_GENERATED_KEYS)) {
                stmt.setInt(1, time.getTreinadorId());
                stmt.setString(2, time.getNomeTime());
                stmt.executeUpdate();

                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        time.setId(rs.getInt(1));
                    }
                }
            }

            try (PreparedStatement stmt = conn.prepareStatement(sqlTimePokemon)) {
                int ordem = 1;
                for (Pokemon p : time.getPokemons()) {
                    stmt.setInt(1, time.getId());
                    stmt.setInt(2, p.getId());
                    stmt.setInt(3, ordem++);
                    stmt.addBatch();
                }
                stmt.executeBatch();
            }

            conn.commit();
        } catch (SQLException e) {
            if (conn != null) {
                conn.rollback();
            }
            throw e;
        } finally {
            if (conn != null) {
                conn.setAutoCommit(true);
                connectionFactory.closeConnection(conn);
            }
        }
    }

    @Override
    public List<Time> listarPorTreinador(int treinadorId) throws SQLException {
        String sql = "SELECT id, treinador_id, nome_time FROM time WHERE treinador_id = ?";
        List<Time> times = new ArrayList<>();

        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, treinadorId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Time time = new Time(rs.getInt("treinador_id"), rs.getString("nome_time"));
                    time.setId(rs.getInt("id"));
                    times.add(time);
                }
            }
        }

        for (Time time : times) {
            time.setPokemons(carregarPokemonsDoTime(time.getId()));
        }

        return times;
    }

    @Override
    public Time buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, treinador_id, nome_time FROM time WHERE id = ?";

        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Time time = new Time(rs.getInt("treinador_id"), rs.getString("nome_time"));
                    time.setId(rs.getInt("id"));
                    time.setPokemons(carregarPokemonsDoTime(time.getId()));
                    return time;
                }
            }
        }
        return null;
    }

    private List<Pokemon> carregarPokemonsDoTime(int timeId) throws SQLException {
        String sql = "SELECT p.id, p.nome, p.tipo, p.tipo2, p.hp, p.ataque, p.defesa, p.velocidade, p.pokedex_number " +
                "FROM pokemon p " +
                "JOIN time_pokemon tp ON tp.pokemon_id = p.id " +
                "WHERE tp.time_id = ? " +
                "ORDER BY tp.ordem";

        List<Pokemon> pokemons = new ArrayList<>();

        try (Connection conn = connectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, timeId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    TipoPokemon tipo1 = TipoPokemon.fromEnglish(rs.getString("tipo"));
                    TipoPokemon tipo2 = null;
                    String tipo2Str = rs.getString("tipo2");
                    if (tipo2Str != null && !tipo2Str.isEmpty()) {
                        tipo2 = TipoPokemon.fromEnglish(tipo2Str);
                    }

                    Pokemon p = PokemonFactory.criar(
                            rs.getInt("id"), tipo1, tipo2, rs.getString("nome"),
                            rs.getInt("hp"), rs.getInt("hp"),
                            rs.getInt("ataque"), rs.getInt("defesa"), 
                            rs.getInt("velocidade"), rs.getInt("pokedex_number"));

                    // Carregar ataques do Pokemon
                    List<Ataque> ataques = ataqueDAO.buscarPorPokemonId(p.getId());
                    for (Ataque a : ataques) {
                        p.adicionarAtaque(a);
                    }

                    pokemons.add(p);
                }
            }
        }

        return pokemons;
    }
}
