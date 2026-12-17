package br.com.rpg.model;

import br.com.rpg.exception.PersonagemMortoException;

public class Mago extends Personagem {

    private static final int CUSTO_BOLA_DE_FOGO = 25;

    public Mago(String nome, int nivel, int vidaMaxima, int manaMaxima, int ataque, int defesa, int velocidade) {
        super(nome, nivel, vidaMaxima, manaMaxima, ataque, defesa, velocidade);
    }

    @Override
    public String usarHabilidadeEspecial(Personagem alvo) {
        validarPodeAgir();
        if (!alvo.estaVivo()) {
            throw new PersonagemMortoException(alvo.getNome() + " já está derrotado.");
        }

        gastarMana(CUSTO_BOLA_DE_FOGO);

        int danoMagico = Math.max(1, (int) Math.round(getAtaqueTotal() * 1.4));
        alvo.receberDano(danoMagico);

        return getNome() + " lançou Bola de Fogo em " + alvo.getNome() + " ignorando a defesa e causando " + danoMagico + " de dano!";
    }
}