/*
 * Disciplina: 2026-PCAP
 * Projeto   : MeuApp v5.0 - o Fliperama em Java (Aula 33)
 * Autor     : Rafael Glinski de Oliveira
 * LIAC      : Menu validado e cadastro em uma lista de fichas Jogador,
 *             com apelido e partidas guardados juntos.
 */
import java.util.ArrayList;
import java.util.Scanner;

class Jogador {
    String apelido;
    int partidas;
}

public class Fliperama {
    static final String DONO = "Rafael Glinski de Oliveira";
    static Scanner teclado = new Scanner(System.in);
    static ArrayList<Jogador> jogadores = new ArrayList<>();

    static void linha() {
        System.out.println("========================================");
    }

    static void titulo(String texto) {
        linha();
        System.out.println("   " + texto);
        linha();
    }

    static int lerInteiro() {
        int numero = -1;
        if (teclado.hasNextInt()) {
            numero = teclado.nextInt();
        }
        teclado.nextLine();
        return numero;
    }

    static int lerNumero(String mensagem, int minimo, int maximo) {
        int numero;
        System.out.print(mensagem + ": ");
        numero = lerInteiro();
        while (numero < minimo || numero > maximo) {
            System.out.print("Opcao invalida! Tente de novo: ");
            numero = lerInteiro();
        }
        return numero;
    }

    static String lerTexto(String mensagem) {
        System.out.print(mensagem + ": ");
        return teclado.nextLine().trim();
    }

    static int buscar(ArrayList<Jogador> jogadores, String procurado) {
        for (int i = 0; i < jogadores.size(); i++) {
            if (jogadores.get(i).apelido.equals(procurado)) {
                return i;
            }
        }
        return -1;
    }

    static void cadastrar() {
        titulo("NOVO JOGADOR");
        String apelido = lerTexto("Apelido");
        if (apelido.isEmpty()) {
            System.out.println("O apelido nao pode ficar vazio.");
            return;
        }
        if (buscar(jogadores, apelido) != -1) {
            System.out.println("Esse apelido ja esta cadastrado.");
            return;
        }
        Jogador novo = new Jogador();
        novo.apelido = apelido;
        novo.partidas = 0;
        jogadores.add(novo);
        System.out.println("Jogador " + novo.apelido + " cadastrado.");
    }

    static void listar() {
        titulo("JOGADORES CADASTRADOS");
        if (jogadores.size() == 0) {
            System.out.println("Nenhum jogador cadastrado ainda.");
        } else {
            for (int i = 0; i < jogadores.size(); i++) {
                Jogador jogador = jogadores.get(i);
                System.out.println((i + 1) + ". " + jogador.apelido
                        + " | " + jogador.partidas + " partidas");
            }
        }
    }

    static void mostrarMenu() {
        linha();
        System.out.println("   FLIPERAMA DO " + DONO);
        linha();
        System.out.println("[1] Adivinhe o Numero");
        System.out.println("[2] Cadastrar jogador");
        System.out.println("[3] Listar jogadores");
        System.out.println("[0] Sair");
        linha();
    }

    public static void main(String[] args) {
        int opcao;
        do {
            mostrarMenu();
            opcao = lerNumero("Sua escolha", 0, 3);
            if (opcao == 1) {
                System.out.println("O jogo entra na Fase 3.");
            } else if (opcao == 2) {
                cadastrar();
            } else if (opcao == 3) {
                listar();
            }
        } while (opcao != 0);

        titulo("ATE A PROXIMA!");
        teclado.close();
    }
}
