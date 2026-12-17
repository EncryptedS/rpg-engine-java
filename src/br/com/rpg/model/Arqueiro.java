package br.com.rpg.model;

import br.com.rpg.exception.PersonagemMortoException;
import java.util.concurrent.ThreadLocalRandom;

public class Arqueiro extends Personagem {

    private static final int CUSTO_DISPARO_PRECISO = 20;
    private static final double CHANCE_CRITICO = 0.50;

    public Arqueiro(String nome, int nivel, int vidaMaxima, int manaMaxima, int ataque, int defesa, int velocidade) {
        super(nome, nivel, vidaMaxima, manaMaxima, ataque, defesa, velocidade);
    }

    @Override
    public String usarHabilidadeEspecial(Personagem alvo) {
        validarPodeAgir();
        if (!alvo.estaVivo()) {
            throw new PersonagemMortoException(alvo.getNome() + " já está derrotado.");
        }

        gastarMana(CUSTO_DISPARO_PRECISO);

        int danoBase = calcularDanoFisico(getAtaqueTotal(), alvo.getDefesa());
        boolean critico = ThreadLocalRandom.current().nextDouble() < CHANCE_CRITICO;
        int danoFinal = critico ? danoBase * 2 : danoBase;

        alvo.receberDano(danoFinal);

        String detalheCritico = critico ? " (ACERTO CRÍTICO!)" : "";
        return getNome() + " disparou uma flecha precisa em " + alvo.getNome() + " causando " + danoFinal + " de dano" + detalheCritico + "!";
    }
}