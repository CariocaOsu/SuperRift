package personagens;

public class LoboTrevoguari extends Personagem {
    public LoboTrevoguari() {
        super("Lobo Trevoguari");
    }

    @Override
    public String poderPersonagem() {
        return "Uma vez por partida, pode descartar a carta do proprio monte e puxar a proxima carta uma vez por jogo.";
    }
}

