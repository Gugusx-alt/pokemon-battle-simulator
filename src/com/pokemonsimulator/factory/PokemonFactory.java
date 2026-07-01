package com.pokemonsimulator.factory;

import com.pokemonsimulator.model.*;

public class PokemonFactory {

    private static final PokemonFactory instance = new PokemonFactory();

    private PokemonFactory() {}

    public static PokemonFactory getInstance() {
        return instance;
    }

    // Criar com tipo único (compatibilidade retroativa)
    public static Pokemon criar(TipoPokemon tipo, String nome, int hpMaximo, int ataque, int defesa, int velocidade) {
        return new PokemonGenerico(nome, tipo, null, hpMaximo, ataque, defesa, velocidade, 0);
    }

    // Criar com dual type
    public static Pokemon criar(TipoPokemon tipo1, TipoPokemon tipo2, String nome, int hpMaximo, int ataque, int defesa, int velocidade, int pokedexNumber) {
        return new PokemonGenerico(nome, tipo1, tipo2, hpMaximo, ataque, defesa, velocidade, pokedexNumber);
    }

    // Criar com ID e tipo único (compatibilidade retroativa)
    public static Pokemon criar(int id, TipoPokemon tipo, String nome, int hpMaximo, int hpAtual, int ataque, int defesa, int velocidade) {
        Pokemon p = criar(tipo, nome, hpMaximo, ataque, defesa, velocidade);
        p.setId(id);
        p.setHpAtual(hpAtual);
        return p;
    }

    // Criar com ID, dual type e pokedex number (usado pelo DAO)
    public static Pokemon criar(int id, TipoPokemon tipo1, TipoPokemon tipo2, String nome, 
                                int hpMaximo, int hpAtual, int ataque, int defesa, 
                                int velocidade, int pokedexNumber) {
        Pokemon p = new PokemonGenerico(nome, tipo1, tipo2, hpMaximo, ataque, defesa, velocidade, pokedexNumber);
        p.setId(id);
        p.setHpAtual(hpAtual);
        return p;
    }
}
