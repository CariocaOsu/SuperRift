package model;

import personagens.Personagem;
import java.util.Scanner;
import java.util.List;

public class JogadorHumano extends Jogador {

    public JogadorHumano(String nome, Personagem personagem) {
        super(nome, personagem);
    }

    @Override
    public int escolherAtributo(Scanner kb) {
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

        if (usar == 1) {
            System.out.println("Escolha o índice do item que deseja usar:");
            int indiceItem = kb.nextInt();
            Item itemUsado = usarItem(indiceItem);
            if (itemUsado != null) {
                System.out.println("Item usado: " + itemUsado.getNomeItem());
                return itemUsado;
            } else {
                System.out.println("Índice inválido. Nenhum item foi usado.");
            }
        }
        return null;
    }

    @Override
    public Atributos usarPoderPersonagem(List<Jogador> jogadoresAtivos, Scanner kb){
        if(!getPersonagem().isPoderUsado()){
            System.out.println(getPersonagem().poderPersonagem());

            System.out.println("Deseja ativar o poder na rodada?");
        }
    }
}