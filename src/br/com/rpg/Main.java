package br.com.rpg;

import br.com.rpg.model.Arma;
import br.com.rpg.model.Arqueiro;
import br.com.rpg.model.Guerreiro;
import br.com.rpg.model.Mago;
import br.com.rpg.model.Personagem;
import br.com.rpg.model.Pocao;
import br.com.rpg.service.CombateService;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        CombateService combate = new CombateService();

        // Criando personagens e equipando armas
        Personagem guerreiro = new Guerreiro("Thorn", 1, 120, 40, 22, 14, 10);
        guerreiro.equiparArma(new Arma("Espada Longa", 8));
        guerreiro.adicionarItem(new Pocao("Poção de Vida", 35));

        Personagem mago = new Mago("Aelar", 1, 85, 90, 26, 6, 14);
        mago.equiparArma(new Arma("Cajado Arcano", 6));

        // Apenas para já deixar o Arqueiro pronto para testes futuros
        Personagem arqueiro = new Arqueiro("Lyra", 1, 95, 60, 20, 8, 16);
        arqueiro.equiparArma(new Arma("Arco Composto", 7));

        System.out.println("=== STATUS INICIAL ===");
        System.out.println(guerreiro);
        System.out.println(mago);
        System.out.println();

        int rodada = 1;
        while (guerreiro.estaVivo() && mago.estaVivo()) {
            System.out.println("--- Rodada " + rodada + " ---");

            // Exemplo de uso de poção pelo guerreiro quando estiver com pouca vida
            if (guerreiro.getVidaAtual() <= 50 && !guerreiro.getInventario().isEmpty()) {
                System.out.println(combate.usarConsumivel(guerreiro, 0, guerreiro));
            }

            boolean guerreiroUsaEspecial = (rodada % 2 == 1);
            boolean magoUsaEspecial = (rodada % 2 == 0);

            List<String> logs = combate.executarRodada(guerreiro, mago, guerreiroUsaEspecial, magoUsaEspecial);
            for (String log : logs) {
                System.out.println(log);
            }

            System.out.println("HP " + guerreiro.getNome() + ": " + guerreiro.getVidaAtual()
                    + " | HP " + mago.getNome() + ": " + mago.getVidaAtual());
            System.out.println();

            rodada++;
        }

        Personagem vencedor = guerreiro.estaVivo() ? guerreiro : mago;
        System.out.println("=== FIM DE COMBATE ===");
        System.out.println("Vencedor: " + vencedor.getNome() + "!");
    }
}