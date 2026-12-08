package model;
import game.Jogo;

import personagens.Personagem;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public abstract class Jogador {
    private List<Cartas> monte;
    private List<Item> itens;
    private String nomeJogador;
    private Personagem personagem;
    private int pontos = 0;

    public Jogador(String nomeJogador, Personagem personagem, int pontos) {
        this.nomeJogador = nomeJogador;
        this.personagem = personagem;
        this.monte = new ArrayList<>();
        this.itens = new ArrayList<>();
        this.pontos = pontos;
    }

    public int getPontos(){
        return pontos;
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

    public int getQuantidadeItens(){
        return this.itens.size();
    }

    public void adicionarItem(Item item) {
        this.itens.add(item);
    }

    public void adicionarCarta(Cartas carta) {
        this.monte.add(carta);
    }

    public boolean temCartas() {
        return !this.monte.isEmpty();       // Verifica se o jogador possui cartas no monte.
    }

    public boolean temItens() {
        return !this.itens.isEmpty();       // Verifica se o jogador possui itens.
    }

    public Cartas CartaAtual() { // Metodo para o jogador ver a sua carta do topo do baralho.
        if (!temCartas()) { // Caso  o jogador nao possua cartas, vai retornar null.
            return null;
        } else {
            return monte.get(0);
        }
    }

    public Cartas tirarCartaDoMonte() { // Metodo para puxar a carta do topo do monte e remove-la do mesmo.
        if (!temCartas()) { // Caso  o jogador nao possua cartas, vai retornar null.
            return null;
        } else {
            Cartas carta = monte.remove(0); // Caso o jogador tenha cartas, vai remover a carta do topo e retorna o mesmo.
            System.out.println("Carta puxada.");
            System.out.println();
            return carta;
        }
    }

    // Metodo para o jogador percorrendo os itens que ele possui.
    public void verItens() {
        if (itens.isEmpty()) {
            System.out.println("Voce nao possui itens!");
        } else {
            System.out.println("Seus itens:");
            for (int i = 0; i < itens.size(); i++) {
                System.out.println( (i +1) + " - " + itens.get(i));
            }
        }
    }

    // Metodo para o jogador usar um item que ele possui.
    public Item usarItem(int indice){
        indice -= 1; // ajeitando bug para escolher indice certo;
        if (indice >= 0 && indice < itens.size()) {
            Item item = itens.get(indice);
            itens.remove(item);
            return item;
        } else {
            return null; // Retorna null caso o índice seja inválido.
        }
    }

    public void colocarCartaNoTopo(Cartas carta) {
        if (carta != null) {
            this.monte.add(0, carta); // Insere no início da fila (topo do monte)
        }
    }

    public void mostrarMonte(){
        Jogo.tempo(3);
        for(int i = 0; i < this.monte.size(); i++){
            System.out.println("=====");
            System.out.println(monte.get(i));
        }
    }

    public void adicionarPontos(int pontos){
        this.pontos += pontos;
    }

    // Metodo abstrato para o jogador escolher o atributo que ele deseja usar na rodada.
    public abstract int escolherAtributo(java.util.Scanner kb);

    // Metodo abstrato para o jogador escolher o item que ele deseja usar na rodada.
    public abstract Item escolherItem(int atributoEscolhido, java.util.Scanner kb);

    public abstract Atributos usarPoderPersonagem(List<Jogador> jogadoresAtivos, Scanner kb);
}
