package com.pokemonsimulator.model;

import java.util.ArrayList;
import java.util.List;

public abstract class Pokemon implements Atacante {

    private int id;
    private String nome;
    private final TipoPokemon tipo;
    private TipoPokemon tipo2;
    private int hpMaximo;
    private int hpAtual;
    private int ataque;
    private int defesa;
    private int velocidade;
    private int pokedexNumber;
    private int nivel;
    private List<Ataque> ataques;
    private String sprite;

    // Construtor com tipo único (compatibilidade retroativa)
    protected Pokemon(String nome, TipoPokemon tipo, int hpMaximo, int ataque, int defesa, int velocidade) {
        this(nome, tipo, null, hpMaximo, ataque, defesa, velocidade, 0);
    }

    // Construtor com dual type e pokedex number
    protected Pokemon(String nome, TipoPokemon tipo, TipoPokemon tipo2, int hpMaximo, int ataque, int defesa, int velocidade, int pokedexNumber) {
        this.nome = nome;
        this.tipo = tipo;
        this.tipo2 = tipo2;
        this.hpMaximo = hpMaximo;
        this.hpAtual = hpMaximo;
        this.ataque = ataque;
        this.defesa = defesa;
        this.velocidade = velocidade;
        this.pokedexNumber = pokedexNumber;
        this.nivel = 50; // Nível padrão para batalhas
        this.ataques = new ArrayList<>();
        this.sprite = gerarSprite();
    }

    protected abstract int calcularDano(Pokemon alvo, Ataque ataque);

    public int atacar(Pokemon alvo, Ataque ataque) {
        if (alvo == null) throw new IllegalArgumentException("Alvo nao pode ser nulo.");
        if (this.estaDerrotado()) throw new IllegalStateException(this.nome + " esta derrotado.");
        if (!ataque.temPp()) throw new IllegalStateException("Sem PP para " + ataque.getNome());

        ataque.usar();
        int dano = calcularDano(alvo, ataque);
        alvo.receberDano(dano);
        return dano;
    }

    public void receberDano(int dano) {
        this.hpAtual = Math.max(this.hpAtual - dano, 0);
    }

    public boolean estaDerrotado() {
        return this.hpAtual <= 0;
    }

    public void restaurarHp() {
        this.hpAtual = this.hpMaximo;
        for (Ataque a : ataques) {
            a.restaurarPp();
        }
    }

    public void adicionarAtaque(Ataque ataque) {
        if (ataques.size() < 4) {
            ataques.add(ataque);
        }
    }

    private String gerarSprite() {
        switch (tipo) {
            case FOGO: return "🔥";
            case AGUA: return "💧";
            case ELETRICO: return "⚡";
            case PLANTA: return "🌿";
            case GELO: return "❄️";
            case LUTADOR: return "👊";
            case VENENO: return "☠️";
            case TERRESTRE: return "🌍";
            case VOADOR: return "🦅";
            case PSIQUICO: return "🔮";
            case INSETO: return "🐛";
            case PEDRA: return "🪨";
            case FANTASMA: return "👻";
            case DRAGAO: return "🐉";
            case NOTURNO: return "🌑";
            case METAL: return "⚙️";
            case FADA: return "🧚";
            default: return "⭐";
        }
    }

    // URL do sprite frontal (para o jogador/aliado)
    public String getSpriteUrl() {
        String nomeFormatado = formatarNomeSprite(nome);
        return "https://play.pokemonshowdown.com/sprites/gen1/" + nomeFormatado + ".png";
    }

    // URL do sprite de costas (para o oponente)
    public String getSpriteUrlBack() {
        String nomeFormatado = formatarNomeSprite(nome);
        return "https://play.pokemonshowdown.com/sprites/gen1-back/" + nomeFormatado + ".png";
    }

    // Formata o nome para a URL do sprite
    private String formatarNomeSprite(String nome) {
        return nome.toLowerCase()
                .replace("'", "")           // Farfetch'd → farfetchd
                .replace(". ", "")          // Mr. Mime → mrmime
                .replace("♀", "-f")       // Nidoran♀ → nidoran-f
                .replace("♂", "-m")         // Nidoran♂ → nidoran-m
                .replace(" ", "-");          // Qualquer espaço → hífen
    }

    // Retorna o tipo formatado (com dual type)
    public String getTipoFormatado() {
        if (tipo2 != null) {
            return tipo + "/" + tipo2;
        }
        return tipo.toString();
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public TipoPokemon getTipo() { return tipo; }
    public TipoPokemon getTipo2() { return tipo2; }
    public void setTipo2(TipoPokemon tipo2) { this.tipo2 = tipo2; }
    public int getHpMaximo() { return hpMaximo; }
    public void setHpMaximo(int hpMaximo) { this.hpMaximo = hpMaximo; }
    public int getHpAtual() { return hpAtual; }
    public void setHpAtual(int hpAtual) { this.hpAtual = hpAtual; }
    public int getAtaque() { return ataque; }
    public void setAtaque(int ataque) { this.ataque = ataque; }
    public int getDefesa() { return defesa; }
    public void setDefesa(int defesa) { this.defesa = defesa; }
    public int getVelocidade() { return velocidade; }
    public void setVelocidade(int velocidade) { this.velocidade = velocidade; }
    public int getPokedexNumber() { return pokedexNumber; }
    public void setPokedexNumber(int pokedexNumber) { this.pokedexNumber = pokedexNumber; }
    public int getNivel() { return nivel; }
    public void setNivel(int nivel) { this.nivel = nivel; }
    public List<Ataque> getAtaques() { return ataques; }
    public void setAtaques(List<Ataque> ataques) { this.ataques = ataques; }
    public String getSprite() { return sprite; }

    @Override
    public String toString() {
        return sprite + " " + nome + " [" + getTipoFormatado() + "] HP: " + hpAtual + "/" + hpMaximo;
    }
}
