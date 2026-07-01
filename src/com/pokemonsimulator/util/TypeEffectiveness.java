package com.pokemonsimulator.util;

import com.pokemonsimulator.model.TipoPokemon;

public class TypeEffectiveness {

    private static final double[][] CHART = new double[18][18];

    static {
        for (int i = 0; i < 18; i++) {
            for (int j = 0; j < 18; j++) {
                CHART[i][j] = 1.0;
            }
        }

        // NORMAL
        CHART[TipoPokemon.NORMAL.ordinal()][TipoPokemon.PEDRA.ordinal()] = 0.5;
        CHART[TipoPokemon.NORMAL.ordinal()][TipoPokemon.METAL.ordinal()] = 0.5;
        CHART[TipoPokemon.NORMAL.ordinal()][TipoPokemon.FANTASMA.ordinal()] = 0.0;

        // FOGO
        CHART[TipoPokemon.FOGO.ordinal()][TipoPokemon.PLANTA.ordinal()] = 2.0;
        CHART[TipoPokemon.FOGO.ordinal()][TipoPokemon.GELO.ordinal()] = 2.0;
        CHART[TipoPokemon.FOGO.ordinal()][TipoPokemon.METAL.ordinal()] = 2.0;
        CHART[TipoPokemon.FOGO.ordinal()][TipoPokemon.INSETO.ordinal()] = 2.0;
        CHART[TipoPokemon.FOGO.ordinal()][TipoPokemon.FOGO.ordinal()] = 0.5;
        CHART[TipoPokemon.FOGO.ordinal()][TipoPokemon.AGUA.ordinal()] = 0.5;
        CHART[TipoPokemon.FOGO.ordinal()][TipoPokemon.PEDRA.ordinal()] = 0.5;
        CHART[TipoPokemon.FOGO.ordinal()][TipoPokemon.DRAGAO.ordinal()] = 0.5;

        // AGUA
        CHART[TipoPokemon.AGUA.ordinal()][TipoPokemon.FOGO.ordinal()] = 2.0;
        CHART[TipoPokemon.AGUA.ordinal()][TipoPokemon.TERRESTRE.ordinal()] = 2.0;
        CHART[TipoPokemon.AGUA.ordinal()][TipoPokemon.PEDRA.ordinal()] = 2.0;
        CHART[TipoPokemon.AGUA.ordinal()][TipoPokemon.AGUA.ordinal()] = 0.5;
        CHART[TipoPokemon.AGUA.ordinal()][TipoPokemon.PLANTA.ordinal()] = 0.5;
        CHART[TipoPokemon.AGUA.ordinal()][TipoPokemon.DRAGAO.ordinal()] = 0.5;

        // ELETRICO
        CHART[TipoPokemon.ELETRICO.ordinal()][TipoPokemon.AGUA.ordinal()] = 2.0;
        CHART[TipoPokemon.ELETRICO.ordinal()][TipoPokemon.VOADOR.ordinal()] = 2.0;
        CHART[TipoPokemon.ELETRICO.ordinal()][TipoPokemon.ELETRICO.ordinal()] = 0.5;
        CHART[TipoPokemon.ELETRICO.ordinal()][TipoPokemon.PLANTA.ordinal()] = 0.5;
        CHART[TipoPokemon.ELETRICO.ordinal()][TipoPokemon.TERRESTRE.ordinal()] = 0.0;
        CHART[TipoPokemon.ELETRICO.ordinal()][TipoPokemon.DRAGAO.ordinal()] = 0.5;

        // PLANTA
        CHART[TipoPokemon.PLANTA.ordinal()][TipoPokemon.AGUA.ordinal()] = 2.0;
        CHART[TipoPokemon.PLANTA.ordinal()][TipoPokemon.TERRESTRE.ordinal()] = 2.0;
        CHART[TipoPokemon.PLANTA.ordinal()][TipoPokemon.PEDRA.ordinal()] = 2.0;
        CHART[TipoPokemon.PLANTA.ordinal()][TipoPokemon.PLANTA.ordinal()] = 0.5;
        CHART[TipoPokemon.PLANTA.ordinal()][TipoPokemon.FOGO.ordinal()] = 0.5;
        CHART[TipoPokemon.PLANTA.ordinal()][TipoPokemon.VOADOR.ordinal()] = 0.5;
        CHART[TipoPokemon.PLANTA.ordinal()][TipoPokemon.VENENO.ordinal()] = 0.5;
        CHART[TipoPokemon.PLANTA.ordinal()][TipoPokemon.METAL.ordinal()] = 0.5;
        CHART[TipoPokemon.PLANTA.ordinal()][TipoPokemon.INSETO.ordinal()] = 0.5;
        CHART[TipoPokemon.PLANTA.ordinal()][TipoPokemon.DRAGAO.ordinal()] = 0.5;

        // GELO
        CHART[TipoPokemon.GELO.ordinal()][TipoPokemon.PLANTA.ordinal()] = 2.0;
        CHART[TipoPokemon.GELO.ordinal()][TipoPokemon.TERRESTRE.ordinal()] = 2.0;
        CHART[TipoPokemon.GELO.ordinal()][TipoPokemon.VOADOR.ordinal()] = 2.0;
        CHART[TipoPokemon.GELO.ordinal()][TipoPokemon.DRAGAO.ordinal()] = 2.0;
        CHART[TipoPokemon.GELO.ordinal()][TipoPokemon.FOGO.ordinal()] = 0.5;
        CHART[TipoPokemon.GELO.ordinal()][TipoPokemon.AGUA.ordinal()] = 0.5;
        CHART[TipoPokemon.GELO.ordinal()][TipoPokemon.METAL.ordinal()] = 0.5;
        CHART[TipoPokemon.GELO.ordinal()][TipoPokemon.GELO.ordinal()] = 0.5;

        // LUTADOR
        CHART[TipoPokemon.LUTADOR.ordinal()][TipoPokemon.NORMAL.ordinal()] = 2.0;
        CHART[TipoPokemon.LUTADOR.ordinal()][TipoPokemon.PEDRA.ordinal()] = 2.0;
        CHART[TipoPokemon.LUTADOR.ordinal()][TipoPokemon.METAL.ordinal()] = 2.0;
        CHART[TipoPokemon.LUTADOR.ordinal()][TipoPokemon.GELO.ordinal()] = 2.0;
        CHART[TipoPokemon.LUTADOR.ordinal()][TipoPokemon.NOTURNO.ordinal()] = 2.0;
        CHART[TipoPokemon.LUTADOR.ordinal()][TipoPokemon.VOADOR.ordinal()] = 0.5;
        CHART[TipoPokemon.LUTADOR.ordinal()][TipoPokemon.VENENO.ordinal()] = 0.5;
        CHART[TipoPokemon.LUTADOR.ordinal()][TipoPokemon.PSIQUICO.ordinal()] = 0.5;
        CHART[TipoPokemon.LUTADOR.ordinal()][TipoPokemon.INSETO.ordinal()] = 0.5;
        CHART[TipoPokemon.LUTADOR.ordinal()][TipoPokemon.FANTASMA.ordinal()] = 0.0;
        CHART[TipoPokemon.LUTADOR.ordinal()][TipoPokemon.FADA.ordinal()] = 0.5;

        // VENENO
        CHART[TipoPokemon.VENENO.ordinal()][TipoPokemon.PLANTA.ordinal()] = 2.0;
        CHART[TipoPokemon.VENENO.ordinal()][TipoPokemon.FADA.ordinal()] = 2.0;
        CHART[TipoPokemon.VENENO.ordinal()][TipoPokemon.VENENO.ordinal()] = 0.5;
        CHART[TipoPokemon.VENENO.ordinal()][TipoPokemon.TERRESTRE.ordinal()] = 0.5;
        CHART[TipoPokemon.VENENO.ordinal()][TipoPokemon.PEDRA.ordinal()] = 0.5;
        CHART[TipoPokemon.VENENO.ordinal()][TipoPokemon.FANTASMA.ordinal()] = 0.5;
        CHART[TipoPokemon.VENENO.ordinal()][TipoPokemon.METAL.ordinal()] = 0.0;

        // TERRESTRE
        CHART[TipoPokemon.TERRESTRE.ordinal()][TipoPokemon.FOGO.ordinal()] = 2.0;
        CHART[TipoPokemon.TERRESTRE.ordinal()][TipoPokemon.ELETRICO.ordinal()] = 2.0;
        CHART[TipoPokemon.TERRESTRE.ordinal()][TipoPokemon.VENENO.ordinal()] = 2.0;
        CHART[TipoPokemon.TERRESTRE.ordinal()][TipoPokemon.PEDRA.ordinal()] = 2.0;
        CHART[TipoPokemon.TERRESTRE.ordinal()][TipoPokemon.METAL.ordinal()] = 2.0;
        CHART[TipoPokemon.TERRESTRE.ordinal()][TipoPokemon.PLANTA.ordinal()] = 0.5;
        CHART[TipoPokemon.TERRESTRE.ordinal()][TipoPokemon.VOADOR.ordinal()] = 0.0;
        CHART[TipoPokemon.TERRESTRE.ordinal()][TipoPokemon.INSETO.ordinal()] = 0.5;

        // VOADOR
        CHART[TipoPokemon.VOADOR.ordinal()][TipoPokemon.PLANTA.ordinal()] = 2.0;
        CHART[TipoPokemon.VOADOR.ordinal()][TipoPokemon.LUTADOR.ordinal()] = 2.0;
        CHART[TipoPokemon.VOADOR.ordinal()][TipoPokemon.INSETO.ordinal()] = 2.0;
        CHART[TipoPokemon.VOADOR.ordinal()][TipoPokemon.METAL.ordinal()] = 0.5;
        CHART[TipoPokemon.VOADOR.ordinal()][TipoPokemon.PEDRA.ordinal()] = 0.5;
        CHART[TipoPokemon.VOADOR.ordinal()][TipoPokemon.ELETRICO.ordinal()] = 0.5;

        // PSIQUICO
        CHART[TipoPokemon.PSIQUICO.ordinal()][TipoPokemon.LUTADOR.ordinal()] = 2.0;
        CHART[TipoPokemon.PSIQUICO.ordinal()][TipoPokemon.VENENO.ordinal()] = 2.0;
        CHART[TipoPokemon.PSIQUICO.ordinal()][TipoPokemon.METAL.ordinal()] = 0.5;
        CHART[TipoPokemon.PSIQUICO.ordinal()][TipoPokemon.PSIQUICO.ordinal()] = 0.5;
        CHART[TipoPokemon.PSIQUICO.ordinal()][TipoPokemon.NOTURNO.ordinal()] = 0.0;

        // INSETO
        CHART[TipoPokemon.INSETO.ordinal()][TipoPokemon.PLANTA.ordinal()] = 2.0;
        CHART[TipoPokemon.INSETO.ordinal()][TipoPokemon.PSIQUICO.ordinal()] = 2.0;
        CHART[TipoPokemon.INSETO.ordinal()][TipoPokemon.NOTURNO.ordinal()] = 2.0;
        CHART[TipoPokemon.INSETO.ordinal()][TipoPokemon.FADA.ordinal()] = 0.5;
        CHART[TipoPokemon.INSETO.ordinal()][TipoPokemon.LUTADOR.ordinal()] = 0.5;
        CHART[TipoPokemon.INSETO.ordinal()][TipoPokemon.VOADOR.ordinal()] = 0.5;
        CHART[TipoPokemon.INSETO.ordinal()][TipoPokemon.VENENO.ordinal()] = 0.5;
        CHART[TipoPokemon.INSETO.ordinal()][TipoPokemon.METAL.ordinal()] = 0.5;
        CHART[TipoPokemon.INSETO.ordinal()][TipoPokemon.FOGO.ordinal()] = 0.5;
        CHART[TipoPokemon.INSETO.ordinal()][TipoPokemon.FANTASMA.ordinal()] = 0.5;

        // PEDRA
        CHART[TipoPokemon.PEDRA.ordinal()][TipoPokemon.FOGO.ordinal()] = 2.0;
        CHART[TipoPokemon.PEDRA.ordinal()][TipoPokemon.GELO.ordinal()] = 2.0;
        CHART[TipoPokemon.PEDRA.ordinal()][TipoPokemon.VOADOR.ordinal()] = 2.0;
        CHART[TipoPokemon.PEDRA.ordinal()][TipoPokemon.INSETO.ordinal()] = 2.0;
        CHART[TipoPokemon.PEDRA.ordinal()][TipoPokemon.LUTADOR.ordinal()] = 0.5;
        CHART[TipoPokemon.PEDRA.ordinal()][TipoPokemon.TERRESTRE.ordinal()] = 0.5;
        CHART[TipoPokemon.PEDRA.ordinal()][TipoPokemon.METAL.ordinal()] = 0.5;

        // FANTASMA
        CHART[TipoPokemon.FANTASMA.ordinal()][TipoPokemon.PSIQUICO.ordinal()] = 2.0;
        CHART[TipoPokemon.FANTASMA.ordinal()][TipoPokemon.FANTASMA.ordinal()] = 2.0;
        CHART[TipoPokemon.FANTASMA.ordinal()][TipoPokemon.NOTURNO.ordinal()] = 0.5;
        CHART[TipoPokemon.FANTASMA.ordinal()][TipoPokemon.NORMAL.ordinal()] = 0.0;
        CHART[TipoPokemon.FANTASMA.ordinal()][TipoPokemon.METAL.ordinal()] = 0.5;

        // DRAGAO
        CHART[TipoPokemon.DRAGAO.ordinal()][TipoPokemon.DRAGAO.ordinal()] = 2.0;
        CHART[TipoPokemon.DRAGAO.ordinal()][TipoPokemon.METAL.ordinal()] = 0.5;
        CHART[TipoPokemon.DRAGAO.ordinal()][TipoPokemon.FADA.ordinal()] = 0.0;

        // NOTURNO
        CHART[TipoPokemon.NOTURNO.ordinal()][TipoPokemon.PSIQUICO.ordinal()] = 2.0;
        CHART[TipoPokemon.NOTURNO.ordinal()][TipoPokemon.FANTASMA.ordinal()] = 2.0;
        CHART[TipoPokemon.NOTURNO.ordinal()][TipoPokemon.NOTURNO.ordinal()] = 0.5;
        CHART[TipoPokemon.NOTURNO.ordinal()][TipoPokemon.LUTADOR.ordinal()] = 0.5;
        CHART[TipoPokemon.NOTURNO.ordinal()][TipoPokemon.FADA.ordinal()] = 0.5;

        // METAL
        CHART[TipoPokemon.METAL.ordinal()][TipoPokemon.GELO.ordinal()] = 2.0;
        CHART[TipoPokemon.METAL.ordinal()][TipoPokemon.PEDRA.ordinal()] = 2.0;
        CHART[TipoPokemon.METAL.ordinal()][TipoPokemon.FADA.ordinal()] = 2.0;
        CHART[TipoPokemon.METAL.ordinal()][TipoPokemon.FOGO.ordinal()] = 0.5;
        CHART[TipoPokemon.METAL.ordinal()][TipoPokemon.AGUA.ordinal()] = 0.5;
        CHART[TipoPokemon.METAL.ordinal()][TipoPokemon.PLANTA.ordinal()] = 0.5;
        CHART[TipoPokemon.METAL.ordinal()][TipoPokemon.METAL.ordinal()] = 0.5;
        CHART[TipoPokemon.METAL.ordinal()][TipoPokemon.ELETRICO.ordinal()] = 0.5;

        // FADA
        CHART[TipoPokemon.FADA.ordinal()][TipoPokemon.DRAGAO.ordinal()] = 2.0;
        CHART[TipoPokemon.FADA.ordinal()][TipoPokemon.LUTADOR.ordinal()] = 2.0;
        CHART[TipoPokemon.FADA.ordinal()][TipoPokemon.NOTURNO.ordinal()] = 2.0;
        CHART[TipoPokemon.FADA.ordinal()][TipoPokemon.FOGO.ordinal()] = 0.5;
        CHART[TipoPokemon.FADA.ordinal()][TipoPokemon.VENENO.ordinal()] = 0.5;
        CHART[TipoPokemon.FADA.ordinal()][TipoPokemon.METAL.ordinal()] = 0.5;
    }

    // Método original (compatibilidade retroativa)
    public static double getEffectiveness(TipoPokemon atacante, TipoPokemon defensor) {
        return CHART[atacante.ordinal()][defensor.ordinal()];
    }

    // NOVO: Calcular multiplicador contra dual type
    public static double calcularMultiplicador(TipoPokemon tipoAtaque, TipoPokemon tipo1Defensor, TipoPokemon tipo2Defensor) {
        double mult1 = getEffectiveness(tipoAtaque, tipo1Defensor);
        double mult2 = (tipo2Defensor != null) ? getEffectiveness(tipoAtaque, tipo2Defensor) : 1.0;
        return mult1 * mult2;
    }

    public static String getEffectivenessText(double mult) {
        if (mult == 0.0) return "Nao tem efeito!";
        if (mult >= 4.0) return "E super efetivo! (4x)";
        if (mult >= 2.0) return "E super efetivo!";
        if (mult <= 0.25) return "Nao e muito efetivo... (0.25x)";
        if (mult <= 0.5) return "Nao e muito efetivo...";
        return "";
    }
}
