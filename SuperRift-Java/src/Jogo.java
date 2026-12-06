import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.HashMap;
import java.util.Scanner;

import model.Atributos;
import model.Cartas;
import model.Jogador;
import model.Item;
import game.ListaCartas;
import game.ListaItens;

public class Jogo {
    private List<Cartas> baralho;
    private List<Jogador> jogadores;
    private List<Item> baralhoDeItens;
    private List<Cartas> monte; // Serve para guardar as cartas na mesa quando uma rodada empatar.
    public List<Jogador> jogadoresAtivos = new ArrayList<>(); // Lista de jogadores que ainda estão ativos no jogo
    private int indiceJogadorAtual; // indice do jogador que vai escolher o atributo na rodada


    public Jogo() {
        this.baralho = ListaCartas.criarCartas();
        this.jogadores = new ArrayList<>();
        this.baralhoDeItens = ListaItens.criarItens();
        this.monte = new ArrayList<>();
        this.jogadoresAtivos = new ArrayList<>();
        this.indiceJogadorAtual = 0;
    }

    public void exibirBoasVindas(String mensagem) {
        System.out.println(mensagem);
    }

    public void distribuirCartas() {

        if (jogadores.size() < 2 || jogadores.size() > 4) {
            System.out.println("O jogo requer entre 2 a 4 jogadores.");
            return;
        }

        Collections.shuffle(baralho);

        for (int i = 0; !baralho.isEmpty(); i++) {
            Jogador jogador = jogadores.get(i % jogadores.size());
            jogador.adicionarCartaAoMonte(baralho.remove(0));
        }

    }

    public void distribuirItens() {

        if (jogadores.size() < 2 || jogadores.size() > 4) {
            System.out.println("O jogo requer entre 2 a 4 jogadores.");
            return;
        }

        Collections.shuffle(baralhoDeItens); // Embaralha os itens antes de distribuí-los

        for (int i = 0; i < jogadores.size() * 4 && !baralhoDeItens.isEmpty(); i++) { // Distribui um item por jogador ate que todos tenham 4 itens.
            Jogador jogador = jogadores.get(i % jogadores.size());
            jogador.adicionarItem(baralhoDeItens.remove(0));
        }
    }

    public void adicionarJogador(Jogador jogador) {
        if (jogadores.size() < 4) {
            this.jogadores.add(jogador);
            this.jogadoresAtivos.add(jogador); // Adiciona o jogador à lista de jogadores ativos
        }
    }

    public void adicionarItemAoBaralho(Item item) {
        this.baralhoDeItens.add(item);
    }


    public Jogador getJogadorVez() {
        if (jogadoresAtivos.isEmpty()) {
            return null; // Nenhum jogador ativo
        }
        Jogador jogadorAtual = jogadoresAtivos.get(indiceJogadorAtual);
        indiceJogadorAtual = (indiceJogadorAtual + 1) % jogadoresAtivos.size(); // Atualiza o índice para o próximo jogador ativo
        return jogadorAtual;
    }

    public void regrasJogo(String regras) {
        System.out.println(regras);
    }

    public Jogador comparacao(Map<Jogador, Cartas> mesa, Map<Jogador, Atributos> atributosFinais, int atributo) {
        Jogador temSuperTrunfo = null;
        List<Jogador> temAs = new ArrayList<>();

        for (Map.Entry<Jogador, Cartas> entry : mesa.entrySet()) {
            Jogador jogador = entry.getKey();
            Cartas carta = entry.getValue();

            if (carta.isSuperTrunfo()) {
                temSuperTrunfo = jogador;
            }

            if (carta.isCartaAs()) {
                temAs.add(jogador);
            }
        }

        if (temSuperTrunfo == null) {
            return compararPorAtributos(atributosFinais, atributo);
        }

        if (temSuperTrunfo != null && temAs.isEmpty()) {
            return temSuperTrunfo;
        } else if (temSuperTrunfo != null && temAs.size() == 1) {
            return temAs.get(0);
        } else if (temSuperTrunfo != null && temAs.size() > 1) {
            Map<Jogador, Atributos> concorrentesAs = new HashMap<>();

            for (Jogador jogador : temAs) {
                concorrentesAs.put(jogador, atributosFinais.get(jogador));
            }
            return compararPorAtributos(concorrentesAs, atributo);
        }
        return null;
    }

    private Jogador compararPorAtributos(Map<Jogador, Atributos> concorrentes, int atributo) {
        int maiorValor = -1;
        int valorAtual = 0;
        Jogador vencedor = null;
        boolean empatou = false;

        for (Map.Entry<Jogador, Atributos> entry : concorrentes.entrySet()) {
            Jogador jogador = entry.getKey();
            Atributos attr = entry.getValue();

            switch (atributo) {
                case 1:
                    valorAtual = attr.getDanoDeAtaque();
                    break;
                case 2:
                    valorAtual = attr.getMagia();
                    break;
                case 3:
                    valorAtual = attr.getVida();
                    break;
                case 4:
                    valorAtual = attr.getArmadura();
                    break;
                case 5:
                    valorAtual = attr.getResistenciaMagica();
                    break;
            }
            if (valorAtual > maiorValor) {
                maiorValor = valorAtual;
                vencedor = jogador;
                empatou = false;
            } else if (valorAtual == maiorValor) {
                empatou = true;
            }
        }

        if (empatou) {
            return null; // Retorna null em caso de empate
        } else {
            return vencedor;
        }

    }

    public void executarRodada(Scanner kb) {
        Jogador jogadorAtual = getJogadorVez();
        if (jogadorAtual == null) {
            return;
        }
        Map<Jogador, Cartas> mesa = new HashMap<>();
        Map<Jogador, Atributos> atributosFinais = new HashMap<>();

        System.out.println("Jogador: " + jogadorAtual.getNomeJogador() + "Carta: " + jogadorAtual.verCartaTopo());
        System.out.println("Escolha um atributo para comparar nesta rodada\n: 1 - Dano de Ataque\n2 - Magia\n3 - Vida\n4 - Armadura\n5 - Resistencia Magica");
        int atributoEscolhido = kb.nextInt();

        for (Jogador jogador : jogadoresAtivos) {

            System.out.println("Carta do jogador " + jogador.getNomeJogador() + ": " + jogador.verCartaTopo());
            System.out.println("Atributos da carta do jogador " + jogador.verCartaTopo().getAtributos());

            Cartas carta = jogador.puxarCartaDoMonte();
            mesa.put(jogador, carta);
            Atributos attrFinal = carta.getAtributos();

            jogador.verItens();

            System.out.println("Deseja usar algum item? (1 - Sim, 2 - Nao)");
            int usarItem = kb.nextInt();

            if (usarItem == 1) {
                System.out.println("Escolha o índice do item que deseja usar:");
                int indiceItem = kb.nextInt();
                Item itemUsado = jogador.usarItem(indiceItem);
                if (itemUsado != null) {
                    attrFinal = attrFinal.somarAtributos(itemUsado.getAtributos());
                    System.out.println("Item usado: " + itemUsado.getNomeItem());
                } else {
                    System.out.println("Índice inválido. Nenhum item foi usado.");
                }
            }
            atributosFinais.put(jogador, attrFinal);
        }
        Jogador vencedor = comparacao(mesa, atributosFinais, atributoEscolhido);
        this.monte.addAll(mesa.values());

        if (vencedor != null) {
            System.out.println("O vencedor da rodada é: " + vencedor.getNomeJogador());
            for (Cartas carta : this.monte) {
                vencedor.adicionarCartaAoMonte(carta);
            }
            this.monte.clear();
        } else if (vencedor == null) {
            System.out.println("A rodada empatou! As cartas vão para o final da fila.");
        }

        jogadoresAtivos.removeIf(jogador -> !jogador.temCartas()); // Remove jogadores que não têm mais cartas do jogo

        if (!jogadoresAtivos.isEmpty()) {
            indiceJogadorAtual = indiceJogadorAtual % jogadoresAtivos.size();
        }
    }

        public boolean fimDeJogo() {
            return jogadoresAtivos.size() <= 1;
        }

        public Jogador getVencedor() {
            if (jogadoresAtivos.size() == 1) {
                return jogadoresAtivos.get(0);
            }
            return null;
        }

    }
