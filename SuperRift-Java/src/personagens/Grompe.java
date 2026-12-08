package personagens;

import model.Jogador;
import model.Atributos;
import model.Cartas;
import java.util.List;
import java.util.Scanner;

public class Grompe extends Personagem {
    public Grompe() {
        super("Grompe", false);
    }

    @Override
    public String poderPersonagem() {
        return "Uma vez por partida, o Grompe pode descartar a carta do proprio monte a qualquer momento antes de equipar o item.\nA carta vai ir ao final do baralho.";
    }

    @Override
    public Atributos usarPoder(Jogador usuario, List<Jogador> jogadoresAtivos, Scanner kb) {
        if (isPoderUsado()) {
            System.out.println("O poder do Grompo ja foi usado nessa partida.");
            return null;
        }

        if (usuario.getQuantidadeCartas() > 1) {
            Cartas cartaTopo = usuario.tirarCartaDoMonte();
            usuario.adicionarCarta(cartaTopo);
            setPoderUsado(true);

            System.out.println("Poder ativado! A carta: " + cartaTopo.getNomeCarta() + " voltou para o final da sua mao.");

            if(usuario instanceof model.JogadorHumano) {
                System.out.println("Nova carta:" + usuario.CartaAtual());
            }
        } else {
            System.out.println("Voce precisa de mais de uma carta para usar o poder.");
        }

        return null;
        }
    }
