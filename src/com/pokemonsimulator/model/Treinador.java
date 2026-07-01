package com.pokemonsimulator.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Treinador {

    private int id;
    private String nome;
    private LocalDateTime dataCadastro;

    public Treinador() {
    }

    public Treinador(String nome) {
        this.nome = nome;
        this.dataCadastro = LocalDateTime.now();
    }

    public Treinador(int id, String nome, LocalDateTime dataCadastro) {
        this.id = id;
        this.nome = nome;
        this.dataCadastro = dataCadastro;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    @Override
    public String toString() {
        return nome;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Treinador treinador = (Treinador) o;
        return id == treinador.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}