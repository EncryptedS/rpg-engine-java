package br.com.rpg.exception;

public class ManaInsuficienteException extends RuntimeException{
    public ManaInsuficienteException(String mensagem){
        super(mensagem);
    }
}
