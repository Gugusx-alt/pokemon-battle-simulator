package com.pokemonsimulator.exception;

/**
 * Lançada quando uma regra de negócio é violada
 * (ex: time com mais de 6 Pokémon, tipo inválido, etc).
 * Separada de SQLException, que é tratada nos DAOs.
 */
public class RegraNegocioException extends Exception {

    public RegraNegocioException(String mensagem) {
        super(mensagem);
    }

    public RegraNegocioException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
