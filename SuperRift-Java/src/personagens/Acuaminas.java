package personagens;

import model.Jogador;
import model.Atributos;
import model.Cartas;

import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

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
            System.out.println("O poder da Acuamina ja foi usado na partida");
            return null;
        }


        List<Jogador> oponentes = new ArrayList<>();
        for (Jogador j : jogadoresAtivos) {
            if (j != usuario) {
                oponentes.add(j);
            }
        }

        System.out.println("Escolha o jogador que voce quer ver o topo da carta.");
        for(int i = 0; i <= oponentes.size() - 1; i ++){
            System.out.println( (i + 1) + "- " + oponentes.get(i).getNomeJogador());
        }

        // feita por IA para JogadorBot.Java nao travar no kb.nextInt();.
        if (usuario instanceof model.JogadorBot) {
            java.util.Random rand = new java.util.Random();
            Jogador alvoBot = oponentes.get(rand.nextInt(oponentes.size()));
            System.out.println(usuario.getNomeJogador() + " (Bot) espiou a carta de " + alvoBot.getNomeJogador() + ".");

            if (rand.nextBoolean()) {
                Cartas cartaDoAlvo = alvoBot.tirarCartaDoMonte();
                Cartas cartaDaAcuamina = usuario.tirarCartaDoMonte();
                alvoBot.colocarCartaNoTopo(cartaDaAcuamina);
                usuario.colocarCartaNoTopo(cartaDoAlvo);
                System.out.println(usuario.getNomeJogador() + " (Bot) trocou de carta com " + alvoBot.getNomeJogador() + "!");
            } else {
                System.out.println(usuario.getNomeJogador() + " (Bot) decidiu manter a propria carta.");
            }
            setPoderUsado(true);
            return null;
        }
        // fim do codigo da IA


        int escolha = kb.nextInt();

        Jogador alvo = oponentes.get(escolha - 1);


        System.out.println("Carta do: " + alvo.getNomeJogador() + ": " + alvo.CartaAtual());

        System.out.println("Deseja trocar? (1 - Sim | 2 - Nao");
        int trocar = kb.nextInt();

        if(trocar == 1){
        Cartas cartaDoAlvo = alvo.tirarCartaDoMonte();
        Cartas cartaDaAcuamina = usuario.tirarCartaDoMonte();

        alvo.colocarCartaNoTopo(cartaDaAcuamina);
        usuario.colocarCartaNoTopo(cartaDoAlvo);

        setPoderUsado(true);

        } else {
            System.out.println("A Acuamina nao quis trocar a carta.");
            setPoderUsado(true);
        }

        return null;

    }
}
