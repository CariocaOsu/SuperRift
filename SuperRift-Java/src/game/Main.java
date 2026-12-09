package game;

import model.Jogador;
import model.JogadorHumano;
import personagens.Personagem;
import personagens.LoboTrevoguari;
import personagens.Grompe;
import personagens.Acuaminas;
import personagens.Kruges;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        int opc = -1;

        while (opc != 0) {

            System.out.println("\nBem-vindo ao SuperRift!");
            System.out.println("Escolha uma opcao:\n1 - Iniciar Jogo\n2 - Regras do Jogo\n0 - Sair");
            System.out.println();

            try {
                opc = kb.nextInt();
                kb.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Opcao invalida. Por favor, escolha uma opcao valida.");
                kb.nextLine();
                opc = -1;
            }

            switch (opc) {
                case 1:
                    Jogo jogo = new Jogo();

                    List<Personagem> personagens = new ArrayList<>(List.of(
                            new LoboTrevoguari(),
                            new Grompe(),
                            new Acuaminas(),
                            new Kruges()
                    ));

                    int qtdJogadores = 0;
                    while (qtdJogadores < 2 || qtdJogadores > 4) {
                        System.out.print("\nQuantos jogadores vao participar? (2 a 4): ");
                        try {
                            qtdJogadores = kb.nextInt();
                            kb.nextLine();
                            if (qtdJogadores < 2 || qtdJogadores > 4) {
                                System.out.println("Numero invalido! O jogo aceita de 2 a 4 jogadores.");
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Digite apenas numeros entre 2 e 4.");
                            kb.nextLine();
                        }
                    }

                    for (int i = 1; i <= qtdJogadores; i++) {
                        System.out.print("\nDigite o nome do Jogador " + i + ": ");
                        String nomeJogador = kb.nextLine();

                        Personagem escolhido = null;
                        while (escolhido == null) {
                            System.out.println("\n" + nomeJogador + ", escolha seu personagem (0 para ver poderes):");
                            for (int j = 0; j < personagens.size(); j++) {
                                System.out.println((j + 1) + " - " + personagens.get(j).getNomePersonagem() + "\n");
                            }

                            try {
                                int escolha = kb.nextInt();
                                kb.nextLine();
                                if (escolha == 0) {
                                    for (Personagem p : personagens) {
                                        System.out.println(p.getNomePersonagem() + ": " + p.poderPersonagem() + "\n");
                                    }
                                } else if (escolha >= 1 && escolha <= personagens.size()) {
                                    escolhido = personagens.remove(escolha - 1);
                                    System.out.println(nomeJogador + " escolheu: " + escolhido.getNomePersonagem() + "!");
                                    System.out.println("\n".repeat(25));
                                } else {
                                    System.out.println("Opcao invalida!");
                                }
                            } catch (InputMismatchException e) {
                                System.out.println("Digite apenas numeros.");
                                kb.nextLine();
                            }
                        }

                        jogo.adicionarJogador(new JogadorHumano(nomeJogador + " (" + escolhido.getNomePersonagem() + ")", escolhido));
                    }

                    jogo.distribuirCartas();
                    jogo.distribuirItens();

                    int rodada = 1;
                    while (!jogo.fimDeJogo()) {
                        System.out.println("===== RODADA " + rodada + " =====");
                        jogo.executarRodada(kb);
                        rodada++;
                    }

                    Jogador vencedor = jogo.getVencedor();
                    if (vencedor != null) {
                        System.out.println("==== VENCEDOR DA PARTIDA: " + vencedor.getNomeJogador() + " ===== ");
                    } else {
                        System.out.println("O JOGO TERMINOU EM EMPATE! D:");
                    }
                    break;

                case 2:
                    int opcaoRegras = -1;
                    while (opcaoRegras != 0) {

                        List<Personagem> personagens1 = new ArrayList<>(List.of(
                                new LoboTrevoguari(),
                                new Grompe(),
                                new Acuaminas(),
                                new Kruges()
                        ));

                        System.out.println("Regras do SuperRift.\n1 - Campeões\n2 - Itens\n3 - Personagens\n4 - Como Jogar\n5 - Como ganhar\n0 - Voltar.");
                        try {
                            opcaoRegras = kb.nextInt();
                            kb.nextLine();
                        } catch (InputMismatchException e) {
                            System.out.println("Por favor, digite apenas numeros de 0 a 5.");
                            kb.nextLine();
                            opcaoRegras = -1;
                        }

                        switch (opcaoRegras) {
                            case 1:
                                System.out.println("Campeoes são as cartas que representam os personagens do jogo, cada um campeao possui atributos diferentes com base em sua função.\n" +
                                        "Cada campeao possui atributos de Dano, Magia, Vida, Armadura, Resistência Magica.\n" +
                                        "Esses atributos devem ser comparados com os atributos de outros campeoes para determinar o vencedor da rodada.");
                                break;

                            case 2:
                                System.out.println("Itens são cartas que podem ser usadas para aumentar os atributos de um campeão. Cada item possui um atributo especifico que soma com o atributo dos campeões.\n" +
                                        "Os itens podem ser usados uma vez por rodada e são escolhidos antes de comparar os atributos dos campeões.\n");
                                break;

                            case 3:
                                System.out.println("Personagens são os jogadores do jogo. Cada jogador deve escolher um personagem para jogar," +
                                        "\ncada personagem possui uma habilidade especial que pode ser usada uma vez por partida.\n");
                                for (Personagem p : personagens1) {
                                    System.out.println(p.getNomePersonagem() + ": " + p.poderPersonagem() + "\n");
                                }
                                break;

                            case 4:
                                System.out.println("Como jogar o SuperRift:\n1. Cada jogador escolhe um personagem para jogar.\n2. Os jogadores recebem aleatoriamente cartas embaralhadas para compararem seus atributos.\n3. O jogador com o maior valor em um atributo específico vence a rodada.\n4. O vencedor ganha +3 pontos a cada rodada ganha. Se houver empates, os jogadores empatados ganham +1 ponto.");
                                break;

                            case 5:
                                System.out.println("Como ganhar o SuperRift:\nO objetivo do jogo é conseguir o maior acúmulo de pontos possível até a 8 rodada.");
                                break;
                        }
                    }
                    break;

                case 0:
                    System.out.println("Muito obrigado por jogar! <3 :)");
                    kb.close();
                    break;
            }
        }
    }
}