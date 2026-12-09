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
        Jogo.tempo(2);
        int attr = 0;
        while (attr < 1 || attr > 5) {
            System.out.println(getNomeJogador() + ", escolha um atributo para comparar nesta rodada:\n1 - Dano de Ataque\n2 - Magia\n3 - Vida\n4 - Armadura\n5 - Resistencia Magica");
            try {
                attr = kb.nextInt();
                kb.nextLine();
                if (attr < 1 || attr > 5) {
                    System.out.println("Escolha um numero entre 1 e 5.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Digite apenas numeros.");
                kb.nextLine();
            }
        }
        return attr;
    }

    @Override
    public Item escolherItem(int atributoEscolhido, Scanner kb) {
        if (!temItens()) {
            return null;
        }
        System.out.println("Seus itens:");
        verItens();

        int usar = 0;
        while (usar != 1 && usar != 2) {
            System.out.println("Deseja usar algum item? (1 - Sim | 2 - Nao)");
            try {
                usar = kb.nextInt();
                kb.nextLine();
                if (usar != 1 && usar != 2) {
                    System.out.println("Opcao invalida! Digite (1 - Sim | 2 - Nao)");
                }
            } catch (InputMismatchException e) {
                System.out.println("Digite apenas numeros. (1 - Sim | 2 - Nao)");
                kb.nextLine();
            }
        }

        if (usar == 1) {
            Item itemUsado = null;
            while (itemUsado == null) {
                System.out.println("Escolha o indice do item que deseja usar (0 para cancelar):");
                try {
                    int indiceItem = kb.nextInt();
                    kb.nextLine();
                    if (indiceItem == 0) {
                        return null;
                    }
                    itemUsado = usarItem(indiceItem);
                    if (itemUsado != null) {
                        Jogo.tempo(2);
                        System.out.println("Voce usou o item: " + itemUsado.getNomeItem());
                        return itemUsado;
                    } else {
                        System.out.println("Indice invalido. Nenhum item foi usado.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Por favor, digite apenas numeros.");
                    kb.nextLine();
                }
            }
        }
        return null;
    }

    @Override
    public Atributos usarPoderPersonagem(List<Jogador> jogadoresAtivos, Scanner kb) {
        if (getPersonagem() != null && !getPersonagem().isPoderUsado()) {
            System.out.println(getNomeJogador() + ", o poder do seu personagem esta disponivel.");

            int escolha = 0;
            while (escolha != 1 && escolha != 2) {
                System.out.println(" - Deseja ativar o poder na rodada? (1 - Sim | 2 - Nao)");
                try {
                    escolha = kb.nextInt();
                    kb.nextLine();
                    if (escolha != 1 && escolha != 2) {
                        System.out.println("Opcao invalida! Por favor, digite (1 - Sim | 2 - Nao)");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Por favor, digite apenas numeros (1 - Sim | 2 - Nao)");
                    kb.nextLine();
                }
            }

            if (escolha == 1) {
                Jogo.tempo(2);
                return getPersonagem().usarPoder(this, jogadoresAtivos, kb);
            }
        }
        return null;
    }
}