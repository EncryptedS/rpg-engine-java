package br.com.rpg.model;

public class Personagem {

    private String nome;
    private int vidaMaxima;
    private int vidaAtual;
    private int ataque;

    public Personagem(String nome, int vidaMaxima, int ataque) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do personagem não pode ser vazio.");
        }
        if (vidaMaxima <= 0) {
            throw new IllegalArgumentException("A vida máxima deve ser maior que zero.");
        }
        if (ataque < 0) {
            throw new IllegalArgumentException("O ataque não pode ser negativo.");
        }

        this.nome = nome;
        this.vidaMaxima = vidaMaxima;
        this.vidaAtual = vidaMaxima;
        this.ataque = ataque;
    }

    public void receberDano(int dano) {
        if (dano < 0) {
            throw new IllegalArgumentException("O dano não pode ser negativo.");
        }
        this.vidaAtual = Math.max(0, this.vidaAtual - dano);
    }

    public boolean estaVivo() {
        return this.vidaAtual > 0;
    }

    public String getNome() {
        return nome;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getVidaAtual() {
        return vidaAtual;
    }

    public int getAtaque() {
        return ataque;
    }

    @Override
    public String toString() {
        return nome + " [HP: " + vidaAtual + "/" + vidaMaxima + " | ATK: " + ataque + "]";
    }
}