package model;

import personagens.Personagem;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class JogadorBot extends Jogador {
    private Random random;

    public JogadorBot(String nomeJogador, Personagem personagem) {
        super(nomeJogador, personagem);
        this.random = new Random();
    }

    @Override
    public int escolherAtributo(Scanner kb) {
        Cartas carta = CartaAtual();
        if (carta == null || carta.getAtributos() == null) {
            return random.nextInt(5) + 1;
        }

        // O bot analisa a carta do topo e escolhe o maior atributo dela
        Atributos attr = carta.getAtributos();
        int[] valores = {
                attr.getDanoDeAtaque(),      // 1
                attr.getMagia(),             // 2
                attr.getVida(),              // 3
                attr.getArmadura(),          // 4
                attr.getResistenciaMagica()  // 5
        };

        int melhorIndice = 0;
        for (int i = 1; i < valores.length; i++) {
            if (valores[i] > valores[melhorIndice]) {
                melhorIndice = i;
            }
        }

        int escolha = melhorIndice + 1;
        System.out.println(getNomeJogador() + " (Bot) escolheu o atributo " + escolha + ".");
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
                System.out.println(getNomeJogador() + " (Bot) equipou o item: " + escolhido.getNomeItem());
            }
            return escolhido;
        }

        return null;
    }

    // Método auxiliar para o Bot decidir automaticamente se ativa o poder do Personagem na rodada
    public Atributos decidirUsarPoder(List<Jogador> jogadoresAtivos, Scanner kb) {
        if (getPersonagem() != null && !getPersonagem().isPoderUsado()) {
            // 40% de chance de ativar o poder a cada rodada enquanto estiver disponível
            if (random.nextInt(100) < 40) {
                System.out.println(getNomeJogador() + " (Bot) decidiu ativar o poder de " + getPersonagem().getNomePersonagem() + "!");
                return getPersonagem().usarPoder(this, jogadoresAtivos, kb);
            }
        }
        return null;
    }
}