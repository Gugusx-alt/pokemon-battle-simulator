package com.pokemonsimulator.model;

import com.pokemonsimulator.util.TypeEffectiveness;

public class PokemonGenerico extends Pokemon {

    // Construtor com tipo único (compatibilidade retroativa)
    public PokemonGenerico(String nome, TipoPokemon tipo, int hpMaximo, int ataque, int defesa, int velocidade) {
        super(nome, tipo, hpMaximo, ataque, defesa, velocidade);
    }

    // Construtor com dual type e pokedex number
    public PokemonGenerico(String nome, TipoPokemon tipo1, TipoPokemon tipo2, 
                           int hpMaximo, int ataque, int defesa, int velocidade, int pokedexNumber) {
        super(nome, tipo1, tipo2, hpMaximo, ataque, defesa, velocidade, pokedexNumber);
    }

    @Override
    protected int calcularDano(Pokemon alvo, Ataque ataque) {
        // STAB: Same Type Attack Bonus (1.5x se o ataque for do mesmo tipo do Pokémon)
        double stab = 1.0;
        if (ataque.getTipo() == getTipo() || ataque.getTipo() == getTipo2()) {
            stab = 1.5;
        }

        // Efetividade contra ambos os tipos do alvo
        double effectiveness = TypeEffectiveness.calcularMultiplicador(
            ataque.getTipo(), alvo.getTipo(), alvo.getTipo2()
        );

        // Fator aleatório entre 0.85 e 1.0
        double random = 0.85 + Math.random() * 0.15;

        // Fórmula de dano estilo Pokémon (simplificada)
        int danoBase = (int) (((2 * getNivel() / 5.0 + 2) * ataque.getPoder() * (getAtaque() / (double) alvo.getDefesa())) / 50 + 2);
        int dano = (int) (danoBase * stab * effectiveness * random);

        // Mensagem de efetividade
        if (effectiveness > 1.0) {
            System.out.println(">>> E super efetivo! (" + effectiveness + "x)");
        } else if (effectiveness < 1.0 && effectiveness > 0) {
            System.out.println(">>> Nao e muito efetivo... (" + effectiveness + "x)");
        } else if (effectiveness == 0) {
            System.out.println(">>> Nao teve efeito! (" + effectiveness + "x)");
        }

        return Math.max(dano, 1);
    }
}
