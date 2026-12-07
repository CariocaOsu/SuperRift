package model;

import personagens.Personagem;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public abstract class Jogador {
    private List<Cartas> monte;
    private List<Item> itens;
    private String nomeJogador;
    private Personagem personagem;

    public Jogador(String nomeJogador, Personagem personagem) {
        this.nomeJogador = nomeJogador;
        this.personagem = personagem;
        this.monte = new ArrayList<>();
        this.itens = new ArrayList<>();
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
        return !this.monte.isEmpty(); // Verifica se o jogador possui cartas no monte.
    }

    public boolean temItens() {
        return !this.itens.isEmpty(); // Verifica se o jogador possui itens.
    }

    public Cartas CartaAtual() { // Metodo para o jogador ver a sua carta do topo do baralho.
        if (!temCartas()) { // Caso  o jogador nao possua cartas, vai retornar null.
            return null;
        } else {
            System.out.println("Carta:"); // Exibe a carta do topo do baralho do jogador.
            return monte.get(0);
        }
    }

    public Cartas tirarCartaDoMonte() { // Metodo para puxar a carta do topo do monte e remove-la do mesmo.
        if (!temCartas()) { // Caso  o jogador nao possua cartas, vai retornar null.
            return null;
        } else {
            Cartas carta = monte.remove(0); // Caso o jogador tenha cartas, vai remover a carta do topo e retorna o mesmo.
            System.out.println("Carta puxada:");
            return carta;
        }
    }

    public void verItens() { // Metodo para o jogador ver os itens que ele possui.
        if (itens.isEmpty()) { // Caso o jogador nao possua itens, exibe a mensagem de que ele nao possui itens.
            System.out.println("Voce nao possui itens!");
        } else { // E caso o jogador possua itens, exibe os nomes dos itens que ele possui percorrendo a lista de itens.
            System.out.println("Seus itens:");
            for (int i = 0; i < itens.size(); i++) {
                System.out.println(i + " - " + itens.get(i));
            }
        }
    }

    public Item usarItem(int indice) { // Metodo para o jogador usar um item que ele possui.
        if (indice >= 0 && indice < itens.size()) { // Verifica se o índice do item que o jogador deseja usar é válido.
            Item item = itens.get(indice);  // Pega o item da lista de itens do jogador.
            itens.remove(item); // Remove o item da lista de itens do jogador.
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
        for(int i = 0; i < this.monte.size(); i++){
            System.out.println(monte.get(i));
        }
    }

    public abstract int escolherAtributo(java.util.Scanner kb); // Metodo abstrato para o jogador escolher o atributo que ele deseja usar na rodada.

    public abstract Item escolherItem(int atributoEscolhido, java.util.Scanner kb); // Metodo abstrato para o jogador escolher o item que ele deseja usar na rodada.

    public abstract Atributos usarPoderPersonagem(List<Jogador> jogadoresAtivos, Scanner kb);
}
