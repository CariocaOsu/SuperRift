// CLASSE FEITA PELA IA PARA O JOGO SER JOGAVEL.

package model;

import personagens.Personagem;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class JogadorBot extends Jogador {
    private Random random;

    public JogadorBot(String nomeJogador, Personagem personagem) {
        super(nomeJogador, personagem, 0);
        this.random = new Random();
    }

    @Override
    public int escolherAtributo(Scanner kb) {

        // O bot analisa a carta do topo e escolhe o maior atributo dela
        String[] nomesAtributos = {
            "Dano de Ataque",
            "Magia",
            "Vida",
            "Armadura",
            "Resistencia Magica"
        };

        Cartas carta = CartaAtual();
        int escolha;

        if(carta == null || carta.getAtributos() == null) {
            escolha = random.nextInt(5) + 1;
        } else {
            Atributos attr = carta.getAtributos();
            int[] valores = {
                    attr.getDanoDeAtaque(),
                    attr.getMagia(),
                    attr.getVida(),
                    attr.getArmadura(),
                    attr.getResistenciaMagica()

            };

            int indice = 0;
            for(int i = 0; i < valores.length; i++) {
                if(valores[i] > valores[indice]) {
                    indice = i;
                }
            }
            escolha = indice + 1;
        }

        System.out.println(getNomeJogador() + " (Bot) escolheu o atributo " + nomesAtributos[escolha-1] + ".\n");

        return escolha;
    }

    @Override
    public Item escolherItem(int atributoEscolhido, Scanner kb) {
        if (!temItens()) {
            return null;
        }

        // 50% de chance de o bot decidir equipar um item na rodada
        if (random.nextBoolean()) {
            int indiceAleatorio = random.nextInt(getQuantidadeItens());
            Item escolhido = usarItem(indiceAleatorio);
            if (escolhido != null) {
                System.out.println(getNomeJogador() + " equipou o item: " + escolhido.getNomeItem() + "\n");
            }
            return escolhido;
        }

        return null;
    }

    // Método auxiliar para o Bot decidir automaticamente se ativa o poder do Personagem na rodada
    @Override
    public Atributos usarPoderPersonagem(List<Jogador> jogadoresAtivos, Scanner kb) {
        if (getPersonagem() != null && !getPersonagem().isPoderUsado()) {
            // 40% de chance de ativar o poder a cada rodada enquanto estiver disponível
            if (random.nextInt(100) < 40) {
                System.out.println(getNomeJogador() + " decidiu ativar o poder de " + getPersonagem().getNomePersonagem() + "!");
                return getPersonagem().usarPoder(this, jogadoresAtivos, kb);
            }
        }
        return null;
    }
}