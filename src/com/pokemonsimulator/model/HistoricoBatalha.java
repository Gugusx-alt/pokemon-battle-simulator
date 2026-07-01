package com.pokemonsimulator.model;

import java.time.LocalDateTime;

/**
 * Representa um registro de batalha já finalizada, vindo direto do banco
 * (linha da tabela "batalha" já com nomes resolvidos via JOIN, pra exibir
 * na tela de Ranking/Histórico sem precisar de consultas extras).
 */
public class HistoricoBatalha {

    private int id;
    private String nomeTreinador1;
    private String nomeTreinador2;
    private String nomeVencedor;
    private LocalDateTime dataBatalha;

    public HistoricoBatalha(int id, String nomeTreinador1, String nomeTreinador2,
                             String nomeVencedor, LocalDateTime dataBatalha) {
        this.id = id;
        this.nomeTreinador1 = nomeTreinador1;
        this.nomeTreinador2 = nomeTreinador2;
        this.nomeVencedor = nomeVencedor;
        this.dataBatalha = dataBatalha;
    }

    public int getId() {
        return id;
    }

    public String getNomeTreinador1() {
        return nomeTreinador1;
    }

    public String getNomeTreinador2() {
        return nomeTreinador2;
    }

    public String getNomeVencedor() {
        return nomeVencedor;
    }

    public LocalDateTime getDataBatalha() {
        return dataBatalha;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s vs %s -> Vencedor: %s",
                dataBatalha, nomeTreinador1, nomeTreinador2, nomeVencedor);
    }
}
