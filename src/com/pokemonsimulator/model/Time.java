package com.pokemonsimulator.model;

import java.util.ArrayList;
import java.util.List;

public class Time {

    private static final int MAX_POKEMON_POR_TIME = 6;

    private int id;
    private int treinadorId;
    private String nomeTime;
    private List<Pokemon> pokemons;

    public Time() {
        this.pokemons = new ArrayList<>();
    }

    public Time(int treinadorId, String nomeTime) {
        this.treinadorId = treinadorId;
        this.nomeTime = nomeTime;
        this.pokemons = new ArrayList<>();
    }

    public void adicionarPokemon(Pokemon pokemon) {
        if (pokemons.size() >= MAX_POKEMON_POR_TIME) {
            throw new IllegalStateException("Time já possui o máximo de " + MAX_POKEMON_POR_TIME + " Pokémon.");
        }
        pokemons.add(pokemon);
    }

    public void removerPokemon(Pokemon pokemon) {
        pokemons.remove(pokemon);
    }

    /**
     * Primeiro Pokémon vivo do time, usado pra definir quem entra em campo.
     */
    public Pokemon getProximoPokemonDisponivel() {
        return pokemons.stream()
                .filter(p -> !p.estaDerrotado())
                .findFirst()
                .orElse(null);
    }

    public boolean todosDerrotados() {
        return pokemons.stream().allMatch(Pokemon::estaDerrotado);
    }

    @Override
    public String toString() {
        return nomeTime + " (ID: " + id + ")";
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getTreinadorId() {
        return treinadorId;
    }

    public void setTreinadorId(int treinadorId) {
        this.treinadorId = treinadorId;
    }

    public String getNomeTime() {
        return nomeTime;
    }

    public void setNomeTime(String nomeTime) {
        this.nomeTime = nomeTime;
    }

    public List<Pokemon> getPokemons() {
        return pokemons;
    }

    public void setPokemons(List<Pokemon> pokemons) {
        this.pokemons = pokemons;
    }
}
