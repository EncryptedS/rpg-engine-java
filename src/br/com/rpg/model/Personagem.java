package br.com.rpg.model;

import br.com.rpg.exception.ManaInsuficienteException;
import br.com.rpg.exception.PersonagemMortoException;

import java.util.ArrayList;
import java.util.List;

public abstract class Personagem {

    private String nome;
    private int nivel;
    private int vidaMaxima;
    private int vidaAtual;
    private int manaMaxima;
    private int manaAtual;
    private int ataque;
    private int defesa;
    private int velocidade;
    private Arma armaEquipada;
    private final List<Consumivel> inventario = new ArrayList<>();

    public Personagem(String nome, int nivel, int vidaMaxima, int manaMaxima, int ataque, int defesa, int velocidade) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do personagem não pode ser vazio.");
        }
        if (nivel < 1) {
            throw new IllegalArgumentException("O nível mínimo é 1.");
        }
        if (vidaMaxima <= 0) {
            throw new IllegalArgumentException("A vida máxima deve ser maior que zero.");
        }
        if (manaMaxima < 0 || ataque < 0 || defesa < 0 || velocidade < 0) {
            throw new IllegalArgumentException("Atributos de combate não podem ser negativos.");
        }

        this.nome = nome;
        this.nivel = nivel;
        this.vidaMaxima = vidaMaxima;
        this.vidaAtual = vidaMaxima;
        this.manaMaxima = manaMaxima;
        this.manaAtual = manaMaxima;
        this.ataque = ataque;
        this.defesa = defesa;
        this.velocidade = velocidade;
    }

    public String atacar(Personagem alvo) {
        validarPodeAgir();
        if (!alvo.estaVivo()) {
            throw new PersonagemMortoException(alvo.getNome() + " já está derrotado.");
        }

        int danoCausado = calcularDanoFisico(getAtaqueTotal(), alvo.getDefesa());
        alvo.receberDano(danoCausado);

        return this.nome + " atacou " + alvo.getNome() + " causando " + danoCausado + " de dano!";
    }

    public abstract String usarHabilidadeEspecial(Personagem alvo);

    protected int calcularDanoFisico(int poderAtaque, int defesaAlvo) {
        return Math.max(1, poderAtaque - (defesaAlvo / 2));
    }

    protected void validarPodeAgir() {
        if (!estaVivo()) {
            throw new PersonagemMortoException(this.nome + " está fora de combate e não pode agir.");
        }
    }

    protected void gastarMana(int custo) {
        if (custo < 0) {
            throw new IllegalArgumentException("O custo de mana não pode ser negativo.");
        }
        if (this.manaAtual < custo) {
            throw new ManaInsuficienteException(
                    this.nome + " não tem mana suficiente (Atual: " + this.manaAtual + ", Necessário: " + custo + ")."
            );
        }
        this.manaAtual -= custo;
    }

    public void receberDano(int dano) {
        if (dano < 0) {
            throw new IllegalArgumentException("O dano não pode ser negativo.");
        }
        this.vidaAtual = Math.max(0, this.vidaAtual - dano);
    }

    public void recuperarVida(int valor) {
        if (valor < 0) {
            throw new IllegalArgumentException("O valor de cura não pode ser negativo.");
        }
        this.vidaAtual = Math.min(this.vidaMaxima, this.vidaAtual + valor);
    }

    public void equiparArma(Arma arma) {
        this.armaEquipada = arma;
    }

    public int getAtaqueTotal() {
        int bonus = (armaEquipada != null) ? armaEquipada.getBonusAtaque() : 0;
        return this.ataque + bonus;
    }

    public void adicionarItem(Consumivel item) {
        if (item == null) {
            throw new IllegalArgumentException("O item não pode ser nulo.");
        }
        this.inventario.add(item);
    }

    public String usarItem(int indice, Personagem alvo) {
        validarPodeAgir();
        if (indice < 0 || indice >= inventario.size()) {
            throw new IllegalArgumentException("Índice de item inválido.");
        }
        Consumivel item = inventario.remove(indice);
        return item.usar(alvo);
    }

    public List<Consumivel> getInventario() {
        return inventario;
    }

    public boolean estaVivo() {
        return this.vidaAtual > 0;
    }

    public String getNome() {
        return nome;
    }

    public int getNivel() {
        return nivel;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getVidaAtual() {
        return vidaAtual;
    }

    public int getManaMaxima() {
        return manaMaxima;
    }

    public int getManaAtual() {
        return manaAtual;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getDefesa() {
        return defesa;
    }

    public int getVelocidade() {
        return velocidade;
    }

    public Arma getArmaEquipada() {
        return armaEquipada;
    }

    @Override
    public String toString() {
        String armaTexto = (armaEquipada != null) ? armaEquipada.getNome() : "Desarmado";
        return String.format("%s (Nv.%d) [HP: %d/%d | MP: %d/%d | ATK: %d | DEF: %d | VEL: %d | Arma: %s]",
                nome, nivel, vidaAtual, vidaMaxima, manaAtual, manaMaxima, getAtaqueTotal(), defesa, velocidade, armaTexto);
    }
}