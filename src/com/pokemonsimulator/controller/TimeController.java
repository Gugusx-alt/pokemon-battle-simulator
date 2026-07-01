package com.pokemonsimulator.controller;

import com.pokemonsimulator.dao.AtaqueDAO;
import com.pokemonsimulator.dao.AtaqueDAOImpl;
import com.pokemonsimulator.dao.TimeDAO;
import com.pokemonsimulator.dao.TimeDAOImpl;
import com.pokemonsimulator.exception.RegraNegocioException;
import com.pokemonsimulator.model.Ataque;
import com.pokemonsimulator.model.Pokemon;
import com.pokemonsimulator.model.Time;

import javax.swing.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TimeController {

    private static final int MIN_POKEMON_POR_TIME = 1;
    private static final int MAX_POKEMON_POR_TIME = 6;

    private final TimeDAO timeDAO = new TimeDAOImpl();
    private final AtaqueDAO ataqueDAO = new AtaqueDAOImpl();

    public void criarTime(int treinadorId, String nomeTime, List<Pokemon> pokemonsSelecionados)
            throws RegraNegocioException {

        if (nomeTime == null || nomeTime.trim().isEmpty()) {
            throw new RegraNegocioException("Nome do time não pode ser vazio.");
        }
        if (pokemonsSelecionados == null || pokemonsSelecionados.size() < MIN_POKEMON_POR_TIME) {
            throw new RegraNegocioException("Selecione pelo menos " + MIN_POKEMON_POR_TIME + " Pokémon para o time.");
        }
        if (pokemonsSelecionados.size() > MAX_POKEMON_POR_TIME) {
            throw new RegraNegocioException("Um time pode ter no máximo " + MAX_POKEMON_POR_TIME + " Pokémon.");
        }

        Time time = new Time(treinadorId, nomeTime.trim());
        for (Pokemon p : pokemonsSelecionados) {
            time.adicionarPokemon(p);
        }

        try {
            timeDAO.salvar(time);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao salvar time.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    public List<Time> listarPorTreinador(int treinadorId) {
        try {
            return timeDAO.listarPorTreinador(treinadorId);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao carregar times.", "Erro", JOptionPane.ERROR_MESSAGE);
            return List.of();
        }
    }

    public Time buscarPorId(int id) {
        try {
            return timeDAO.buscarPorId(id);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao buscar time.", "Erro", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    /**
     * Atualiza os ataques de um Pokemon no banco de dados.
     * Remove os ataques antigos e salva os novos.
     */
    public void atualizarAtaquesDoPokemon(int pokemonId, List<Ataque> ataques) throws SQLException {
        ataqueDAO.excluirAtaquesDoPokemon(pokemonId);

        List<Integer> ataqueIds = new ArrayList<>();
        for (Ataque a : ataques) {
            ataqueIds.add(a.getId());
        }
        ataqueDAO.salvarAtaquesDoPokemon(pokemonId, ataqueIds);
    }
}
