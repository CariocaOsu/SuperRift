package personagens;
import model.Jogador;
import model.Atributos;
import java.util.List;
import java.util.Scanner;

public class Kruges extends Personagem {
    public Kruges(){
        super("Kruges", false);
    }

    @Override
    public String poderPersonagem(){
        return "Concede um escudo de +3 de armadura e + 3 resistencia magica a carta em UMA rodada."; // Apelao, trocar depois!
    }

    @Override
    public Atributos usarPoder(Jogador usuario, List<Jogador> jogadoresAtivos, Scanner kb) {
        if (isPoderUsado()) {
            System.out.println("O poder do Kruges já foi usado nesta partida.");
            return null;
        }

        System.out.println("O poder do Kruges foi ativado! A carta atual receberá +3 de armadura e +3 de resistência mágica nesta rodada.");
        setPoderUsado(true);
        return new Atributos(0,0,0,3,3);

    }

}
