package br.com.rpg.service;

import br.com.rpg.exception.ManaInsuficienteException;
import br.com.rpg.model.Personagem;

import java.util.ArrayList;
import java.util.List;

public class CombateService {

    public List<String> executarRodada(Personagem p1, Personagem p2, boolean p1UsaEspecial, boolean p2UsaEspecial) {
        List<String> logs = new ArrayList<>();

        Personagem primeiro = (p1.getVelocidade() >= p2.getVelocidade()) ? p1 : p2;
        Personagem segundo = (primeiro == p1) ? p2 : p1;
        boolean primeiroUsaEspecial = (primeiro == p1) ? p1UsaEspecial : p2UsaEspecial;
        boolean segundoUsaEspecial = (segundo == p1) ? p1UsaEspecial : p2UsaEspecial;

        logs.add(executarAcao(primeiro, segundo, primeiroUsaEspecial));

        if (segundo.estaVivo()) {
            logs.add(executarAcao(segundo, primeiro, segundoUsaEspecial));
        }

        return logs;
    }

    private String executarAcao(Personagem atacante, Personagem defensor, boolean usarEspecial) {
        if (usarEspecial) {
            try {
                return atacante.usarHabilidadeEspecial(defensor);
            } catch (ManaInsuficienteException e) {
                return atacante.getNome() + " tentou usar habilidade especial, mas não tinha mana! "
                        + atacante.atacar(defensor);
            }
        }
        return atacante.atacar(defensor);
    }

    public String usarConsumivel(Personagem usuario, int indiceItem, Personagem alvo) {
        return usuario.usarItem(indiceItem, alvo);
    }
}