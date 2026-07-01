package com.pokemonsimulator.controller;

import com.pokemonsimulator.dao.AtaqueDAO;
import com.pokemonsimulator.dao.AtaqueDAOImpl;
import com.pokemonsimulator.dao.PokemonDAO;
import com.pokemonsimulator.dao.PokemonDAOImpl;
import com.pokemonsimulator.exception.RegraNegocioException;
import com.pokemonsimulator.factory.PokemonFactory;
import com.pokemonsimulator.model.Ataque;
import com.pokemonsimulator.model.Pokemon;
import com.pokemonsimulator.model.TipoPokemon;

import javax.swing.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PokemonController {

    private final PokemonDAO pokemonDAO = new PokemonDAOImpl();
    private final AtaqueDAO ataqueDAO = new AtaqueDAOImpl();

    public Pokemon cadastrar(String nome, TipoPokemon tipo, int hp, int ataque, int defesa, int velocidade, List<Ataque> ataques)
            throws RegraNegocioException {

        if (nome == null || nome.trim().isEmpty()) {
            throw new RegraNegocioException("Nome do Pokemon nao pode ser vazio.");
        }
        if (hp <= 0 || ataque <= 0 || defesa <= 0) {
            throw new RegraNegocioException("HP, ataque e defesa devem ser maiores que zero.");
        }
        if (ataques == null || ataques.size() != 4) {
            throw new RegraNegocioException("Pokemon deve ter exatamente 4 ataques!");
        }

        Pokemon pokemon = PokemonFactory.criar(tipo, nome.trim(), hp, ataque, defesa, velocidade);

        // Adicionar ataques ao Pokemon
        for (Ataque a : ataques) {
            pokemon.adicionarAtaque(a);
        }

        try {
            // PRIMEIRO: salvar o Pokemon (gera o ID)
            pokemonDAO.salvar(pokemon);

            // DEPOIS: salvar os ataques vinculados ao ID gerado
            List<Integer> ataqueIds = new ArrayList<>();
            for (Ataque a : ataques) {
                ataqueIds.add(a.getId());
            }
            ataqueDAO.salvarAtaquesDoPokemon(pokemon.getId(), ataqueIds);

            return pokemon;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao salvar Pokemon: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            throw new RegraNegocioException("Erro ao salvar no banco: " + e.getMessage());
        }
    }

    public List<Pokemon> listarTodos() {
        try {
            List<Pokemon> pokemons = pokemonDAO.listar();

            // Carregar ataques de cada Pokemon
            for (Pokemon p : pokemons) {
                List<Ataque> ataques = ataqueDAO.buscarPorPokemonId(p.getId());
                for (Ataque a : ataques) {
                    p.adicionarAtaque(a);
                }
            }

            return pokemons;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao carregar Pokemon.", "Erro", JOptionPane.ERROR_MESSAGE);
            return List.of();
        }
    }

    public void atualizar(Pokemon pokemon) {
        try {
            pokemonDAO.atualizar(pokemon);

            // Atualizar ataques
            ataqueDAO.excluirAtaquesDoPokemon(pokemon.getId());
            List<Integer> ataqueIds = new ArrayList<>();
            for (Ataque a : pokemon.getAtaques()) {
                ataqueIds.add(a.getId());
            }
            ataqueDAO.salvarAtaquesDoPokemon(pokemon.getId(), ataqueIds);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao atualizar Pokemon.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void excluir(int id) {
        try {
            // Excluir ataques primeiro (foreign key)
            ataqueDAO.excluirAtaquesDoPokemon(id);
            pokemonDAO.excluir(id);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao excluir Pokemon. Verifique se ele nao esta em algum time.",
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    public List<Ataque> buscarAtaquesCompativeis(TipoPokemon tipo) {
        try {
            return ataqueDAO.listarCompativeis(tipo);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao carregar ataques.", "Erro", JOptionPane.ERROR_MESSAGE);
            return List.of();
        }
    }
}