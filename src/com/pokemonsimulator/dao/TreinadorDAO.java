package com.pokemonsimulator.dao;

import com.pokemonsimulator.model.Treinador;

import java.sql.SQLException;
import java.util.List;

public interface TreinadorDAO {

    void salvar(Treinador treinador) throws SQLException;

    Treinador buscarPorId(int id) throws SQLException;

    List<Treinador> listar() throws SQLException;

    void excluir(int id) throws SQLException;
}
