package br.com.rpg.model;

import br.com.rpg.exception.PersonagemMortoException;

public class Guerreiro extends Personagem {

    private static final int CUSTO_GOLPE_ESMAGADOR = 15;

    public Guerreiro(String nome, int nivel, int vidaMaxima, int manaMaxima, int ataque, int defesa, int velocidade) {
        super(nome, nivel, vidaMaxima, manaMaxima, ataque, defesa, velocidade);
    }

    @Override
    public String usarHabilidadeEspecial(Personagem alvo) {
        validarPodeAgir();
        if (!alvo.estaVivo()) {
            throw new PersonagemMortoException(alvo.getNome() + " já está derrotado.");
        }

        gastarMana(CUSTO_GOLPE_ESMAGADOR);

        int poderAmpliado = (int) Math.round(getAtaqueTotal() * 1.5);
        int dano = calcularDanoFisico(poderAmpliado, alvo.getDefesa());
        alvo.receberDano(dano);

        return getNome() + " usou Golpe Esmagador em " + alvo.getNome() + " causando " + dano + " de dano!";
    }
}