package game;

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

public class Jogo {
    private List<Cartas> baralho;
    private List<Jogador> jogadores;
    private List<Item> baralhoDeItens;
    public List<Jogador> jogadoresAtivos;
    private int indiceJogadorAtual;

    public Jogo() {
        this.baralho = ListaCartas.criarCartas();
        this.jogadores = new ArrayList<>();
        this.baralhoDeItens = ListaItens.criarItens();
        this.jogadoresAtivos = new ArrayList<>();
        this.indiceJogadorAtual = 0;
    }

    public static void tempo(int segundos) {
        try {
            Thread.sleep(segundos * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void distribuirCartas() {
        if (jogadores.size() < 2 || jogadores.size() > 4) {
            System.out.println("O jogo requer entre 2 a 4 jogadores.");
            return;
        }

        Collections.shuffle(baralho);

        for (int i = 0; i < jogadores.size() * 8 && !baralho.isEmpty(); i++) {
            Jogador jogador = jogadores.get(i % jogadores.size());
            jogador.adicionarCarta(baralho.remove(0));
        }
    }

    public void distribuirItens() {
        if (jogadores.size() < 2 || jogadores.size() > 4) {
            System.out.println("O jogo requer entre 2 a 4 jogadores.");
            return;
        }

        Collections.shuffle(baralhoDeItens);

        for (int i = 0; i < jogadores.size() * 4 && !baralhoDeItens.isEmpty(); i++) {
            Jogador jogador = jogadores.get(i % jogadores.size());
            jogador.adicionarItem(baralhoDeItens.remove(0));
        }
    }

    public void adicionarJogador(Jogador jogador) {
        if (jogadores.size() < 4) {
            this.jogadores.add(jogador);
            this.jogadoresAtivos.add(jogador);
        }
    }

    public Jogador getJogadorVez() {
        if (jogadoresAtivos.isEmpty()) {
            return null;
        }
        Jogador jogadorAtual = jogadoresAtivos.get(indiceJogadorAtual);
        indiceJogadorAtual = (indiceJogadorAtual + 1) % jogadoresAtivos.size();
        return jogadorAtual;
    }

    private static String nomeAtributo(int atributo) {
        switch (atributo) {
            case 1: return "Dano de Ataque";
            case 2: return "Magia";
            case 3: return "Vida";
            case 4: return "Armadura";
            case 5: return "Resistencia Magica";
            default: return "Atributo desconhecido";
        }
    }

    private static int valorDoAtributo(Atributos attr, int atributo) {
        switch (atributo) {
            case 1: return attr.getDanoDeAtaque();
            case 2: return attr.getMagia();
            case 3: return attr.getVida();
            case 4: return attr.getArmadura();
            case 5: return attr.getResistenciaMagica();
            default: return 0;
        }
    }

    public void mostrarApenasAtributos(Cartas carta, Atributos attr, int atributo) {
        System.out.println("Seu Campeao: " + carta.getNomeCarta());
        System.out.println(nomeAtributo(atributo) + ": " + valorDoAtributo(attr, atributo));
        System.out.println();
    }

    public List<Jogador> comparacao(Map<Jogador, Cartas> mesa, Map<Jogador, Atributos> atributosFinais, int atributo) {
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

        if (temAs.isEmpty()) {
            return List.of(temSuperTrunfo);
        } else if (temAs.size() == 1) {
            return List.of(temAs.get(0));
        } else {
            Map<Jogador, Atributos> concorrentesAs = new HashMap<>();
            for (Jogador jogador : temAs) {
                concorrentesAs.put(jogador, atributosFinais.get(jogador));
            }
            return compararPorAtributos(concorrentesAs, atributo);
        }
    }

    private List<Jogador> compararPorAtributos(Map<Jogador, Atributos> concorrentes, int atributo) {
        List<Jogador> vencedores = new ArrayList<>();
        int maiorValor = -1;

        for (Map.Entry<Jogador, Atributos> entry : concorrentes.entrySet()) {
            Jogador jogador = entry.getKey();
            Atributos attr = entry.getValue();
            int valorAtual = valorDoAtributo(attr, atributo);

            if (valorAtual > maiorValor) {
                maiorValor = valorAtual;
                vencedores.clear();
                vencedores.add(jogador);
            } else if (valorAtual == maiorValor) {
                vencedores.add(jogador);
            }
        }

        return vencedores;
    }

    private void espacamento(Scanner kb) {
        for (Jogador j : jogadoresAtivos) {
            System.out.println("Vez de " + j.getNomeJogador() + " - Aperte ENTER para ver sua carta e itens.");
            kb.nextLine();

            System.out.println("Sua carta:");
            System.out.println(j.CartaAtual());
            System.out.println("Seus itens:");
            j.verItens();

            System.out.println("\n============");
            System.out.println("Pressione ENTER para esconder suas cartas.");
            System.out.println("============");
            kb.nextLine();
            System.out.println("\n".repeat(25));
        }
    }

    public void executarRodada(Scanner kb) {
        Jogador jogadorAtual = getJogadorVez();
        if (jogadorAtual == null) {
            return;
        }

        int attrEscolhido;
        Map<Jogador, Atributos> bonusKruges = new HashMap<>();

        espacamento(kb);

        System.out.println("Lider da rodada: " + jogadorAtual.getNomeJogador());
        bonusKruges.put(jogadorAtual, jogadorAtual.usarPoderPersonagem(jogadoresAtivos, kb));
        attrEscolhido = jogadorAtual.escolherAtributo(kb);

        Map<Jogador, Cartas> mesa = new HashMap<>();
        Map<Jogador, Atributos> atributosFinais = new HashMap<>();

        for (Jogador jogador : jogadoresAtivos) {
            if (jogador != jogadorAtual) {
                System.out.println("\n".repeat(25));
                System.out.println("Passe o teclado para " + jogador.getNomeJogador() + " e aperte ENTER...");
                kb.nextLine();
                System.out.println("Atributo escolhido na rodada: " + nomeAtributo(attrEscolhido) + "\n");
                bonusKruges.put(jogador, jogador.usarPoderPersonagem(jogadoresAtivos, kb));
            }

            Cartas carta = jogador.tirarCartaDoMonte();
            mesa.put(jogador, carta);
            Atributos attrFinal = carta.getAtributos();

            Atributos bonus = bonusKruges.get(jogador);
            if (bonus != null) {
                attrFinal = attrFinal.somarAtributos(bonus);
            }

            Item itemUsado = jogador.escolherItem(attrEscolhido, kb);
            if (itemUsado != null) {
                attrFinal = attrFinal.somarAtributos(itemUsado.getAtributos());
            }

            atributosFinais.put(jogador, attrFinal);
        }

        System.out.println("\n".repeat(25));
        System.out.println("=== Printando cartas da rodada: ===\n");
        for (Jogador jogador : jogadoresAtivos) {
            tempo(2);
            Cartas carta = mesa.get(jogador);
            System.out.println("Carta do jogador(a): " + jogador.getNomeJogador() + "\n");
            System.out.println("Campeão: " + carta.getNomeCarta());
            System.out.println("Codigo: " + carta.getCodigoCarta() + "\n");
            System.out.println("Atributos:");
            System.out.println(atributosFinais.get(jogador));
            System.out.println("================");
        }

        List<Jogador> vencedores = comparacao(mesa, atributosFinais, attrEscolhido);

        tempo(2);
        if (vencedores.size() == 1) {
            Jogador vencedor = vencedores.get(0);
            vencedor.adicionarPontos(3);
            System.out.println("================ VENCEDOR DA RODADA: " + vencedor.getNomeJogador() + " (+3 pontos) ================");
        } else if (vencedores.size() > 1) {
            System.out.print("================ EMPATE NA RODADA (+1 ponto para cada): ");
            for (int i = 0; i < vencedores.size(); i++) {
                Jogador empatado = vencedores.get(i);
                empatado.adicionarPontos(1);
                System.out.print(empatado.getNomeJogador());
                if (i < vencedores.size() - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println(" ================");
        }

        tempo(3);
        jogadoresAtivos.removeIf(jogador -> !jogador.temCartas());

        if (!jogadoresAtivos.isEmpty()) {
            indiceJogadorAtual = indiceJogadorAtual % jogadoresAtivos.size();
        }

        tempo(2);
        System.out.println();
        mostrarPlacar();
    }

    private void mostrarPlacar() {
        System.out.println("=== PLACAR DA RODADA ===");
        for (Jogador jogador : jogadores) {
            System.out.println(jogador.getNomeJogador() + " - " + jogador.getPontos() + " Pontos.");
        }
        System.out.println("==================");
        System.out.println();
    }

    public boolean fimDeJogo() {
        return jogadoresAtivos.isEmpty();
    }

    public Jogador getVencedor() {
        int maiorPontuacao = -1;
        Jogador campeao = null;
        boolean empatou = false;

        for (Jogador jogador : jogadores) {
            if (jogador.getPontos() > maiorPontuacao) {
                maiorPontuacao = jogador.getPontos();
                campeao = jogador;
                empatou = false;
            } else if (jogador.getPontos() == maiorPontuacao) {
                empatou = true;
            }
        }

        if (empatou) {
            return null;
        } else {
            return campeao;
        }
    }
}