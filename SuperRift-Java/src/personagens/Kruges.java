package personagens;

public class Kruges extends Personagem {
    public Kruges(){
        super("Kruges");
    }

    @Override
    public String poderPersonagem(){
        return "Concede um bonus fixo de +3 de armadura e + 3 resistencia magica a todas as suas cartas"; // Apelao, trocar depois!
    }
}
