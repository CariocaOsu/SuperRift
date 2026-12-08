package personagens;

import model.Atributos;
import model.Jogador;
import java.util.List;
import java.util.Scanner;

public abstract class Personagem {
    private String nome;
    private Boolean poderUsado;

    public Personagem(String nome, Boolean poderUsado) {
        this.nome = nome;
        this.poderUsado = false;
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

    public abstract String poderPersonagem();

    public abstract Atributos usarPoder(Jogador usuario, List<Jogador> jogadoresAtivos, Scanner kb);
}
