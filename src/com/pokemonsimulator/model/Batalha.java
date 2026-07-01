package com.pokemonsimulator.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Batalha {

    private int id;
    
    private Treinador treinador1;
    private Treinador treinador2;
    private Time time1;
    private Time time2;
    private Treinador vencedor;
    
    private int treinador1Id;
    private int treinador2Id;
    private Integer vencedorId;
    
    private transient String treinador1Nome;
    private transient String treinador2Nome;
    private transient String vencedorNome;
    
    private LocalDateTime dataBatalha;
    private List<String> logTurnos;

    public Batalha(Treinador treinador1, Treinador treinador2, Time time1, Time time2) {
        this.treinador1 = treinador1;
        this.treinador2 = treinador2;
        this.time1 = time1;
        this.time2 = time2;
        this.treinador1Id = treinador1.getId();
        this.treinador2Id = treinador2.getId();
        this.logTurnos = new ArrayList<>();
    }
    
    public Batalha() {
        this.logTurnos = new ArrayList<>();
    }

    public String getResultado() {
        if (vencedorId == null) return "Empate";
        if (vencedor != null) return vencedor.getNome() + " venceu";
        if (vencedorNome != null) return vencedorNome + " venceu";
        return "Desconhecido";
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Treinador getTreinador1() { return treinador1; }
    public Treinador getTreinador2() { return treinador2; }
    public Treinador getVencedor() { return vencedor; }
    public int getTreinador1Id() { return treinador1Id; }
    public void setTreinador1Id(int treinador1Id) { this.treinador1Id = treinador1Id; }
    public int getTreinador2Id() { return treinador2Id; }
    public void setTreinador2Id(int treinador2Id) { this.treinador2Id = treinador2Id; }
    public Integer getVencedorId() { return vencedorId; }
    public void setVencedorId(Integer vencedorId) { this.vencedorId = vencedorId; }
    public String getTreinador1Nome() { return treinador1Nome; }
    public void setTreinador1Nome(String treinador1Nome) { this.treinador1Nome = treinador1Nome; }
    public String getTreinador2Nome() { return treinador2Nome; }
    public void setTreinador2Nome(String treinador2Nome) { this.treinador2Nome = treinador2Nome; }
    public String getVencedorNome() { return vencedorNome; }
    public void setVencedorNome(String vencedorNome) { this.vencedorNome = vencedorNome; }
    public LocalDateTime getDataBatalha() { return dataBatalha; }
    public void setDataBatalha(LocalDateTime dataBatalha) { this.dataBatalha = dataBatalha; }
    public List<String> getLogTurnos() { return logTurnos; }
}