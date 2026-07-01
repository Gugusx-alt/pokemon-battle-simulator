package com.pokemonsimulator.model;

public class Ataque {

    private int id;
    private String nome;
    private int poder;
    private TipoPokemon tipo;
    private int precisao;      // NOVO
    private int pp;            // NOVO
    private int ppAtual;       // NOVO
    private String categoria;  // NOVO: "FISICO", "ESPECIAL", "STATUS"

    public Ataque() {
    }

    public Ataque(String nome, int poder, TipoPokemon tipo) {
        this(nome, poder, tipo, 100, 10, "FISICO");
    }

    public Ataque(String nome, int poder, TipoPokemon tipo, int precisao, int pp, String categoria) {
        this.nome = nome;
        this.poder = poder;
        this.tipo = tipo;
        this.precisao = precisao;
        this.pp = pp;
        this.ppAtual = pp;
        this.categoria = categoria;
    }

    // Metodos utilitarios
    public void usar() {
        if (ppAtual > 0) ppAtual--;
    }

    public boolean temPp() {
        return ppAtual > 0;
    }

    public void restaurarPp() {
        ppAtual = pp;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public int getPoder() { return poder; }
    public void setPoder(int poder) { this.poder = poder; }
    public TipoPokemon getTipo() { return tipo; }
    public void setTipo(TipoPokemon tipo) { this.tipo = tipo; }
    public int getPrecisao() { return precisao; }
    public void setPrecisao(int precisao) { this.precisao = precisao; }
    public int getPp() { return pp; }
    public void setPp(int pp) { this.pp = pp; }
    public int getPpAtual() { return ppAtual; }
    public void setPpAtual(int ppAtual) { this.ppAtual = ppAtual; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    @Override
    public String toString() {
        return nome + " (" + tipo + ", poder " + poder + ", PP " + ppAtual + "/" + pp + ")";
    }
}