import game.ListaCartas;
import model.Cartas;
import personagens.*;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {

        List<Personagem> personagens = List.of(new LoboTrevoguari(), new Grompe(), new Acuaminas(), new Kruges());
        List<Cartas> Baralho = ListaCartas.criarCartas();
        Scanner kb = new Scanner(System.in);

        Jogo msg = new Jogo();
        Jogo jogo = new Jogo();


        int opc = -1;

        while (opc != 0) {

            msg.exibirBoasVindas("\nBem-vindo ao SuperRift!");
            msg.exibirBoasVindas("Escolha uma opcao:\n1 - Iniciar Jogo\n2 - Regras do Jogo\n0 - Sair");

            try {
                opc = kb.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Opcao invalida. Por favor, escolha uma opcao valida.");
                kb.nextLine(); // Limpa o buffer do scanner
            }
            switch (opc) {
                case 1:

                    //    for(Cartas carta : Baralho) {
                    //        System.out.println(carta);
                    //      Amostra todos os campeoes e seus atributos.
                    //    }

                    Personagem jogador1 = null;

                    System.out.println("Escolha o seu personagem: \n1 - Lobo Trevoguari\n2 - Grompe\n3 - Acuaminas\n4 - Kruges\n0 - Ver poderes dos personagens.");
                    System.out.println("Cada personagem possui habilidades especiais que podem ser usadas uma vez por partida.");
                    System.out.println();

                    while (jogador1 == null) {
                        try {
                            int escolha = kb.nextInt();

                            //    if(escolha == 1) {
                            //        jogador1 = new LoboTrevoguari();
                            //        System.out.println("Voce escolheu: " + jogador1.getNomePersonagem());
                            //    } else if (escolha == 2) {
                            //        jogador1 = new Grompe();
                            //        System.out.println("Voce escolheu: " + jogador1.getNomePersonagem());
                            //    } else if (escolha == 3) {
                            //        jogador1 = new Acuaminas();
                            //        System.out.println("Voce escolheu: " + jogador1.getNomePersonagem());
                            //    } else if (escolha == 4) {
                            //        jogador1 = new Kruges();
                            //        System.out.println("Voce escolheu: " + jogador1.getNomePersonagem());
                            //    } else if (escolha == 0) {
                            //        System.out.println("Poderes dos personagens:");
                            //    for (Personagem personagem : personagens) {
                            //            System.out.println(personagem.getNomePersonagem() + ": " + personagem.poderPersonagem());
                            //            System.out.println();
                            //        }
                            //    } else {
                            //        System.out.println("Opcao invalida. Por favor, escolha um personagem valido.");
                            //    }

                            switch (escolha) {

                                case 1:
                                    jogador1 = new LoboTrevoguari();
                                    System.out.println("Voce escolheu: " + jogador1.getNomePersonagem());
                                    break;
                                case 2:
                                    jogador1 = new Grompe();
                                    System.out.println("Voce escolheu: " + jogador1.getNomePersonagem());
                                    break;
                                case 3:
                                    jogador1 = new Acuaminas();
                                    System.out.println("Voce escolheu: " + jogador1.getNomePersonagem());
                                    break;
                                case 4:
                                    jogador1 = new Kruges();
                                    System.out.println("Voce escolheu: " + jogador1.getNomePersonagem());
                                    break;
                                case 0:
                                    for (Personagem personagem : personagens) {
                                        System.out.println(personagem.getNomePersonagem() + ": " + personagem.poderPersonagem());
                                        System.out.println();
                                    }

                                    System.out.println("\nPor favor, escolha um personagem para continuar. (1 - Lobo Trevoguari, 2 - Grompe, 3 - Acuaminas, 4 - Kruges)");

                            }
                        } catch (Exception e) {
                            System.out.println("Opcao invalida. Por favor, escolha um personagem valido.");
                            kb.nextLine();
                        }
                    }

                        while(!jogo.fimDeJogo()) {
                            jogo.DistribuirCartas(Baralho, jogadoresAtivos);
                            jogo.distribuirItens(jogo.baralhoDeItens, jogadoresAtivos);
                            jogo.executarRodada(kb);
                        }
                    }

                    break;

                case 2:

                    int opcaoRegras = -1;

                    // msg.regrasJogo("\nRegras do SuperRift:\nSuperRift é um jogo de cartas de mesa de 2 a 4 jogadores, onde cada jogador\n" +
                    //        "deve escolher uma carta do seu baralho e comparar os atributos de suas cartas com outros jogadores.\n" +
                    //        "O jogador que tiver o maior valor em um atributo específico vence a rodada e ganha a carta do adversário.\n" +
                    //        "O objetivo do jogo é coletar todas as cartas dos outros jogadores.");
                    while (opcaoRegras != 0) {

                        msg.regrasJogo(("Regras do SuperRift.\n1 - Campeoes\n2 - Itens\n3 - Personagens\n4 - Como Jogar\n5 - Como ganhar\n0 - Voltar."));
                        opcaoRegras = kb.nextInt();
                        switch (opcaoRegras) {
                            case 1:
                                msg.regrasJogo("Campeoes sao as cartas que representam os personagens do jogo, cada um campeao possui atributos diferentes com base em sua função.\n" +
                                        "Cada campeao possui atributos de Dano, Magia, Armadura, Resistência Magica e Vida.\n" +
                                        "Esses atributos devem ser comparados com os atributos de outros campeoes para determinar o vencedor da rodada.");
                                break;

                            case 2:
                                msg.regrasJogo("Itens sao cartas que podem ser usadas para aumentar os atributos de um campeao, cada item possui um atributo especifico que pode ser aumentado.\n" +
                                        "Os itens podem ser usados uma vez por rodada e devem ser escolhidos antes de comparar os atributos dos campeoes.");
                                break;

                            case 3:
                                msg.regrasJogo("Personagens sao os jogadores do jogo. Cada jogador deve escolher um personagem para jogar," +
                                        "\ncada personagem possui uma habilidade especial que pode ser usada uma vez por partida.\n");
                                break;

                            case 4:
                                msg.regrasJogo("Como jogar o SuperRift:\n1. Cada jogador escolhe um personagem para jogar.\n2. Os jogadores escolhem cartas para comparar seus atributos.\n3. O jogador com o maior valor em um atributo específico vence a rodada.\n4. O vencedor ganha a carta do adversário.");
                                break;

                            case 5:
                                msg.regrasJogo("Como ganhar o SuperRift:\nO objetivo do jogo é coletar todas as cartas dos outros jogadores, o jogador que conseguir isso primeiro vence o jogo.");
                                break;

                        }
                    }
                    break;
                case 0:
                    msg.exibirBoasVindas("Obrigado por jogar! <3 =) ");


                }
            }
        }
    }
