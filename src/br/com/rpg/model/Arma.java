package br.com.rpg.model;

public class Arma {
    private final String nome;
    private final int bonusAtaque;

    public Arma(String nome, int bonusAtaque){
        if(nome ==null || nome.isBlank()){
            throw new IllegalArgumentException("O nome da arma não pode ser vazio!");
        }
        if(bonusAtaque <0){
            throw new IllegalArgumentException("O bonus de ataque da arma não pode ser negativo");
        }
        this.nome=nome;
        this.bonusAtaque=bonusAtaque;
    }

    public String getNome(){
        return nome;
    }
    public int getBonusAtaque(){
        return bonusAtaque;
    }

    @Override
    public String toString(){
        return getNome() + "(+"+getBonusAtaque()+" ATK)";
    }
}