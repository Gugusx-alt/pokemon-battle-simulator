package com.pokemonsimulator.model;

/**
 * Tipos de Pokemon suportados (18 tipos da primeira geracao).
 * Agora com suporte a dual-type e conversao de nomes em ingles.
 */
public enum TipoPokemon {
    NORMAL,
    FOGO,
    AGUA,
    ELETRICO,
    PLANTA,
    GELO,
    LUTADOR,
    VENENO,
    TERRESTRE,
    VOADOR,
    PSIQUICO,
    INSETO,
    PEDRA,
    FANTASMA,
    DRAGAO,
    NOTURNO,
    METAL,
    FADA;

    /**
     * Converte nome de tipo em ingles (do banco de dados) para o enum em portugues.
     */
    public static TipoPokemon fromEnglish(String english) {
        if (english == null || english.trim().isEmpty()) {
            return null;
        }
        switch (english.toUpperCase().trim()) {
            case "NORMAL": return NORMAL;
            case "FIRE": return FOGO;
            case "WATER": return AGUA;
            case "ELECTRIC": return ELETRICO;
            case "GRASS": return PLANTA;
            case "ICE": return GELO;
            case "FIGHTING": return LUTADOR;
            case "POISON": return VENENO;
            case "GROUND": return TERRESTRE;
            case "FLYING": return VOADOR;
            case "PSYCHIC": return PSIQUICO;
            case "BUG": return INSETO;
            case "ROCK": return PEDRA;
            case "GHOST": return FANTASMA;
            case "DRAGON": return DRAGAO;
            case "DARK": return NOTURNO;
            case "STEEL": return METAL;
            case "FAIRY": return FADA;
            default: 
                // Tenta converter diretamente (se ja estiver em portugues)
                try {
                    return valueOf(english.toUpperCase().trim());
                } catch (IllegalArgumentException e) {
                    throw new IllegalArgumentException("Tipo desconhecido: " + english);
                }
        }
    }
}