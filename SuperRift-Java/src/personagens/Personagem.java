package personagens;

public abstract class Personagem {
    private String nome;

    public Personagem(String nome) {
        this.nome = nome;
    }

    public String getNomePersonagem() {
        return nome;
    }

    public boolean isPoderUsado() {
        return poderUsado;
    }

    // marca o poder do personagem como usado e nao deixa mais usar durante a partida.z
    protected void setPoderUsado(boolean poderUsado) {
        this.poderUsado = poderUsado;
    }

    public abstract Atributos usarPoder(Jogador usuario, List<Jogador> jogadoresAtivos, Scanner kb);
}
