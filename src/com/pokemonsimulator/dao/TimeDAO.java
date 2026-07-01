package com.pokemonsimulator.dao;

import com.pokemonsimulator.model.Time;

import java.sql.SQLException;
import java.util.List;

public interface TimeDAO {

    void salvar(Time time) throws SQLException;

    List<Time> listarPorTreinador(int treinadorId) throws SQLException;

    Time buscarPorId(int id) throws SQLException;
}