package model;

import personagens.Personagem;
import game.Jogo;
import java.util.Scanner;
import java.util.List;
import java.util.InputMismatchException;

public class JogadorHumano extends Jogador {

    public JogadorHumano(String nome, Personagem personagem) {
        super(nome, personagem, 0);
    }

    @Override
    public int escolherAtributo(Scanner kb) {
        Jogo.tempo(3);
        System.out.println("Escolha um atributo para comparar nesta rodada:\n1 - Dano de Ataque\n2 - Magia\n3 - Vida\n4 - Armadura\n5 - Resistencia Magica");
        return kb.nextInt();
    }

    @Override
    public Item escolherItem(int atributoEscolhido, Scanner kb) {
        if (!temItens()) {
            return null;
        }

        verItens();
        System.out.println("Deseja usar algum item? (1 - Sim, 2 - Nao)");
        int usar = kb.nextInt();
        Jogo.tempo(3);
        System.out.println();

        if (usar == 1) {
            System.out.println("Escolha o índice do item que deseja usar:");
            int indiceItem = kb.nextInt();
            Item itemUsado = usarItem(indiceItem);
            if (itemUsado != null) {
                Jogo.tempo(3);
                System.out.println("Voce usou o item: " + itemUsado.getNomeItem());
                System.out.println();
                return itemUsado;
            } else {
                Jogo.tempo(3);
                System.out.println("Índice inválido. Nenhum item foi usado.");
            }
        }
        return null;
    }

    @Override
    public Atributos usarPoderPersonagem(List<Jogador> jogadoresAtivos, Scanner kb){
        if(getPersonagem() != null && !getPersonagem().isPoderUsado()){
            System.out.println("Seu poder esta disponivel para uso.");
            try {
                System.out.println("Deseja ativar o poder na rodada? (1 - Sim | 2 - Nao)");
            } catch (InputMismatchException e) {
                System.out.println("Por favor, digite um indice valido");
            }
            int escolha = kb.nextInt();

            if(escolha == 1){
                Jogo.tempo(3);
                return getPersonagem().usarPoder(this, jogadoresAtivos, kb);
            }
        }
        return null;
    }
}