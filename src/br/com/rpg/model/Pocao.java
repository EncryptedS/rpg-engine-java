package br.com.rpg.model;

import br.com.rpg.exception.PersonagemMortoException;

public class Pocao implements Consumivel {

    private final String nome;
    private final int valorCura;

    public Pocao(String nome, int valorCura) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome da poção não pode ser vazio.");
        }
        if (valorCura <= 0) {
            throw new IllegalArgumentException("O valor de cura deve ser maior que zero.");
        }
        this.nome = nome;
        this.valorCura = valorCura;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public String usar(Personagem alvo) {
        if (!alvo.estaVivo()) {
            throw new PersonagemMortoException(alvo.getNome() + " já está derrotado e não pode usar " + nome + ".");
        }
        int vidaAntes = alvo.getVidaAtual();
        alvo.recuperarVida(valorCura);
        int vidaRecuperada = alvo.getVidaAtual() - vidaAntes;

        return alvo.getNome() + " usou " + nome + " e recuperou " + vidaRecuperada + " de HP!";
    }
}