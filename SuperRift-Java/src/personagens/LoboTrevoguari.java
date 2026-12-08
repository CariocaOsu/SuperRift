package personagens;

import model.Jogador;
import model.JogadorHumano;
import model.Atributos;
import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Random;

public class LoboTrevoguari extends Personagem {
    private Random random = new Random();

    public LoboTrevoguari() {
        super("Lobo Trevoguari", false);
    }

    @Override
    public String poderPersonagem() {
        return "Uma vez por partida, vai poder observar todo o baralho de um jogador aleatorio.";
    }

    @Override
    public Atributos usarPoder(Jogador usuario, List<Jogador> jogadoresAtivos, Scanner kb) {
        if (isPoderUsado()) {
            System.out.println("O poder do Lobo Trevoguari já foi usado nesta partida.");
            return null;
        }

        List<Jogador> oponentes = new ArrayList<>();
        for(Jogador j : jogadoresAtivos){
            if(j != usuario) {
                oponentes.add(j);
            }
        }

        if (oponentes.isEmpty()){
            return null;
        }

        Jogador alvo = oponentes.get(random.nextInt(oponentes.size()));

        System.out.println("O poder do Lobo Trevoguari foi ativado! Baralho de: " + alvo.getNomeJogador());

        if(usuario instanceof JogadorHumano) {
            alvo.mostrarMonte();
        }

        setPoderUsado(true);
        return null;
    }
}

