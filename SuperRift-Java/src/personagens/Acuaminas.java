package personagens;

import model.Jogador;
import model.Atributos;
import model.Cartas;

import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class Acuaminas extends Personagem {
    public Acuaminas() {
        super("Acuaminas", false);
    }

    @Override
    public String poderPersonagem() {
        return "Uma vez por partida, pode olhar o topo da carta de um unico outro jogador que escolher e se quiser pode trocar antes de todos compararem as suas cartas.";
    }

    @Override
    public Atributos usarPoder(Jogador usuario, List<Jogador> jogadoresAtivos, Scanner kb) {
        if (isPoderUsado()) {
            System.out.println("O poder da Acuaminas ja foi usado na partida.");
            return null;
        }

        List<Jogador> oponentes = new ArrayList<>();
        for (Jogador j : jogadoresAtivos) {
            if (j != usuario) {
                oponentes.add(j);
            }
        }

        int escolha = 0;
        while (escolha < 1 || escolha > oponentes.size()) {
            System.out.println("Escolha o jogador que voce quer ver o topo da carta:");
            for (int i = 0; i < oponentes.size(); i++) {
                System.out.println((i + 1) + " - " + oponentes.get(i).getNomeJogador());
            }
            try {
                escolha = kb.nextInt();
                kb.nextLine();
                if (escolha < 1 || escolha > oponentes.size()) {
                    System.out.println("Opcao invalida! Escolha um jogador da lista.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Digite apenas numeros.");
                kb.nextLine();
            }
        }

        Jogador alvo = oponentes.get(escolha - 1);
        System.out.println("Carta de " + alvo.getNomeJogador() + ": " + alvo.CartaAtual());

        int trocar = 0;
        while (trocar != 1 && trocar != 2) {
            System.out.println("Deseja trocar de carta? (1 - Sim | 2 - Nao)");
            try {
                trocar = kb.nextInt();
                kb.nextLine();
                if (trocar != 1 && trocar != 2) {
                    System.out.println("Opcao invalida! Digite 1 ou 2.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Digite apenas numeros.");
                kb.nextLine();
            }
        }

        if (trocar == 1) {
            Cartas cartaDoAlvo = alvo.tirarCartaDoMonte();
            Cartas cartaDaAcuamina = usuario.tirarCartaDoMonte();

            alvo.colocarCartaNoTopo(cartaDaAcuamina);
            usuario.colocarCartaNoTopo(cartaDoAlvo);
            System.out.println("Cartas trocadas com sucesso! Sua nova carta:\n" + usuario.CartaAtual());
        } else {
            System.out.println("Acuaminas optou por manter a propria carta.");
        }

        setPoderUsado(true);
        return null;
    }
}