package com.pokemonsimulator.model;

/**
 * Contrato para qualquer entidade capaz de atacar em uma batalha.
 */
public interface Atacante {

    /**
     * Executa um ataque contra o alvo, aplicando dano.
     * @param alvo Pokemon que esta recebendo o ataque
     * @param ataque Ataque a ser usado
     * @return dano efetivamente causado
     */
    int atacar(Pokemon alvo, Ataque ataque);
}