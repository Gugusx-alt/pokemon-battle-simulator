package com.pokemonsimulator.dao;

import com.pokemonsimulator.model.Ataque;
import com.pokemonsimulator.model.TipoPokemon;
import java.sql.SQLException;
import java.util.List;

public interface AtaqueDAO {
    List<Ataque> listarTodos() throws SQLException;
    List<Ataque> listarPorTipo(TipoPokemon tipo) throws SQLException;
    List<Ataque> listarCompativeis(TipoPokemon tipoPokemon) throws SQLException;
    Ataque buscarPorId(int id) throws SQLException;
    List<Ataque> buscarPorPokemonId(int pokemonId) throws SQLException;
    void salvarAtaquesDoPokemon(int pokemonId, List<Integer> ataqueIds) throws SQLException;
    void excluirAtaquesDoPokemon(int pokemonId) throws SQLException;
}