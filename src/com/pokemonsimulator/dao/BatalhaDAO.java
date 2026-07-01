package com.pokemonsimulator.dao;

import com.pokemonsimulator.model.Batalha;
import java.sql.SQLException;
import java.util.List;

public interface BatalhaDAO {
    void salvar(Batalha batalha) throws SQLException;
    List<Batalha> listarTodos() throws SQLException;
    List<Batalha> listarPorTreinador(int treinadorId) throws SQLException;
    int contarVitorias(int treinadorId) throws SQLException;
    int contarBatalhas(int treinadorId) throws SQLException;
}