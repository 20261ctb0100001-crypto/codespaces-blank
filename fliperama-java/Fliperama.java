/*
 * Disciplina: 2026-PCAP
 * Projeto   : MeuApp v5.0 - o Fliperama em Java (Aula 33)
 * Autor     : Rafael Glinski de Oliveira
 * LIAC      : Menu validado com Scanner, metodos auxiliares e um laco
 *             que continua ate a opcao 0.
 */
import java.util.Scanner;

public class Fliperama {
    static final String DONO = "Rafael Glinski de Oliveira";
    static Scanner teclado = new Scanner(System.in);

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
                System.out.println("O cadastro entra na Fase 2.");
            } else if (opcao == 3) {
                System.out.println("A lista entra na Fase 2.");
            }
        } while (opcao != 0);

        titulo("ATE A PROXIMA!");
        teclado.close();
    }
}
