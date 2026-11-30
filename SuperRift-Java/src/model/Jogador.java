package model;

import personagens.Personagem;
import java.util.ArrayList;
import java.util.List;


public class Jogador {
    private List<Cartas> monte;
    private String nomeJogador;
    private Personagem personagem;

    public Jogador(String nomeJogadores, Personagem personagem) {
        this.nomeJogador = nomeJogadores;
        this.personagem = personagem;
        this.monte = new ArrayList<>();
    }

    public String getNomeJogador() {
        return nomeJogador ;
    }

    public Personagem getPersonagem() {
        return personagem;
    }

    public void exibirMensagem() {
        if (personagem == null) {
            System.out.println("Nao foi possivel escolher o personagem.");
        } else {
            System.out.println("Personagem: " + personagem.getNomePersonagem());
        }
    }

    public int getQuantidadeCartas(){
        return this.monte.size();
    }

    public void adicionarCartaAoMonte(Cartas carta) {
        this.monte.add(carta);
    }
}
