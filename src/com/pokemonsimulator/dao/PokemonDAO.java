package com.pokemonsimulator.dao;

import com.pokemonsimulator.model.Pokemon;

import java.sql.SQLException;
import java.util.List;

public interface PokemonDAO {

    void salvar(Pokemon pokemon) throws SQLException;

    Pokemon buscarPorId(int id) throws SQLException;

    List<Pokemon> listar() throws SQLException;

    void atualizar(Pokemon pokemon) throws SQLException;

    void excluir(int id) throws SQLException;
}