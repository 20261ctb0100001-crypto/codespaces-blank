/*
 * Disciplina: 2026-PCAP
 * Projeto   : MeuApp v5.0 - Fliperama em Java
 * DONO      : Rafael Glinski de Oliveira
 * LIAC      : Valido as entradas do menu, cadastro e busca de jogadores
 *             com ArrayList e equals(), registro partidas e salvo os dados
 *             em CSV para manter os cadastros entre execucoes.
 */
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Random;
import java.util.Scanner;

public class Fliperama {
    private static final String DONO = "Rafael Glinski de Oliveira";
    private static final Path ARQUIVO = Paths.get("jogadores.csv");
    private static final Scanner teclado = new Scanner(System.in);
    private static final Random sorteio = new Random();
    private static final ArrayList<Jogador> jogadores = new ArrayList<>();

    private static class Carta {
        int cor;
        int numero;

        Carta(int cor, int numero) {
            this.cor = cor;
            this.numero = numero;
        }
    }

    private static final String[] CORES = {
        "Vermelho", "Azul", "Verde", "Amarelo"
    };

    private static void linha() {
        System.out.println("========================================");
    }

    private static void titulo(String texto) {
        linha();
        System.out.println("   " + texto);
        linha();
    }

    private static int lerInteiro(String mensagem, int minimo, int maximo) {
        while (true) {
            System.out.print(mensagem);
            String entrada = teclado.nextLine().trim();
            try {
                int numero = Integer.parseInt(entrada);
                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }
            } catch (NumberFormatException erro) {
                // A entrada sera solicitada novamente.
            }
            System.out.println("Digite um numero entre " + minimo
                    + " e " + maximo + ".");
        }
    }

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return teclado.nextLine().trim();
    }

    private static int buscar(String procurado) {
        for (int i = 0; i < jogadores.size(); i++) {
            if (jogadores.get(i).apelido.equals(procurado)) {
                return i;
            }
        }
        return -1;
    }

    private static int escolherJogador() {
        if (jogadores.size() == 0) {
            System.out.println("Cadastre um jogador antes de jogar.");
            return -1;
        }
        String nome = lerTexto("Digite seu apelido: ");
        int posicao = buscar(nome);
        if (posicao == -1) {
            System.out.println("Cadastre esse apelido antes de jogar.");
        }
        return posicao;
    }

    private static void salvar() {
        try (BufferedWriter escritor = Files.newBufferedWriter(ARQUIVO)) {
            for (Jogador jogador : jogadores) {
                escritor.write(jogador.apelido + "," + jogador.partidas);
                escritor.newLine();
            }
        } catch (IOException erro) {
            System.out.println("Erro ao salvar os jogadores: "
                    + erro.getMessage());
        }
    }

    private static void carregar() {
        if (!Files.exists(ARQUIVO)) {
            System.out.println("Nenhum arquivo anterior. Cadastro iniciado vazio.");
            return;
        }

        int carregados = 0;
        try (BufferedReader leitor = Files.newBufferedReader(ARQUIVO)) {
            String linhaArquivo;
            while ((linhaArquivo = leitor.readLine()) != null) {
                String[] dados = linhaArquivo.split(",", -1);
                if (dados.length != 2) {
                    continue;
                }
                String nome = dados[0].trim();
                try {
                    int total = Integer.parseInt(dados[1].trim());
                    if (!nome.isEmpty() && total >= 0 && buscar(nome) == -1) {
                        Jogador jogador = new Jogador();
                        jogador.apelido = nome;
                        jogador.partidas = total;
                        jogadores.add(jogador);
                        carregados++;
                    }
                } catch (NumberFormatException erro) {
                    // Ignora somente a linha que estiver com dados invalidos.
                }
            }
        } catch (IOException erro) {
            System.out.println("Erro ao carregar os jogadores: "
                    + erro.getMessage());
        }
        System.out.println(carregados + " jogador(es) carregado(s).");
    }

    private static void cadastrar() {
        titulo("NOVO JOGADOR");
        String apelido = lerTexto("Apelido: ");
        if (apelido.isEmpty() || apelido.contains(",")
                || apelido.contains("\n") || apelido.contains("\r")) {
            System.out.println("Apelido invalido.");
            return;
        }
        if (buscar(apelido) != -1) {
            System.out.println("Esse apelido ja esta cadastrado.");
            return;
        }
        Jogador novo = new Jogador();
        novo.apelido = apelido;
        novo.partidas = 0;
        jogadores.add(novo);
        salvar();
        System.out.println("Jogador cadastrado com sucesso!");
    }

    private static void listar() {
        titulo("JOGADORES CADASTRADOS");
        if (jogadores.size() == 0) {
            System.out.println("Nenhum jogador cadastrado ainda.");
        } else {
            for (int i = 0; i < jogadores.size(); i++) {
                Jogador jogador = jogadores.get(i);
                System.out.println((i + 1) + ". " + jogador.apelido
                        + " - " + jogador.partidas + " partida(s)");
            }
        }
        System.out.println("Total de jogadores: " + jogadores.size());
    }

    private static void excluir() {
        if (jogadores.size() == 0) {
            System.out.println("Nenhum jogador para excluir.");
            return;
        }
        listar();
        String nome = lerTexto("Apelido que deseja excluir: ");
        int posicao = buscar(nome);
        if (posicao == -1) {
            System.out.println("Jogador nao encontrado.");
            return;
        }
        int confirmar = lerInteiro("Confirmar exclusao? (1 sim / 0 nao): ", 0, 1);
        if (confirmar == 0) {
            System.out.println("Exclusao cancelada.");
            return;
        }
        jogadores.remove(posicao);
        salvar();
        System.out.println("Jogador excluido com sucesso!");
    }

    private static void alterar() {
        if (jogadores.size() == 0) {
            System.out.println("Nenhum jogador para alterar.");
            return;
        }
        listar();
        int numero = lerInteiro("Numero do jogador que deseja alterar: ",
                1, jogadores.size());
        int posicao = numero - 1;
        String novo = lerTexto("Novo apelido: ");
        int encontrado = buscar(novo);
        if (novo.isEmpty() || novo.contains(",")
                || (encontrado != -1 && encontrado != posicao)) {
            System.out.println("Apelido invalido ou ja cadastrado.");
            return;
        }
        jogadores.get(posicao).apelido = novo;
        salvar();
        System.out.println("Apelido alterado com sucesso!");
    }

    private static void registrarPartida(int posicao) {
        jogadores.get(posicao).partidas++;
        salvar();
    }

    private static void adivinhe() {
        int posicao = escolherJogador();
        if (posicao == -1) return;

        titulo("ADIVINHE O NUMERO");
        int segredo = sorteio.nextInt(100) + 1;
        int tentativas = 0;
        int palpite;
        System.out.println("Tente descobrir o numero de 1 a 100.");
        do {
            palpite = lerInteiro("Seu palpite: ", 1, 100);
            tentativas++;
            if (palpite < segredo) {
                System.out.println("Maior!");
            } else if (palpite > segredo) {
                System.out.println("Menor!");
            }
        } while (palpite != segredo);

        System.out.println("Acertou em " + tentativas + " tentativa(s), "
                + jogadores.get(posicao).apelido + "!");
        registrarPartida(posicao);
    }

    private static void caraOuCoroa() {
        int posicao = escolherJogador();
        if (posicao == -1) return;

        titulo("CARA OU COROA");
        System.out.println("1 - Cara\n2 - Coroa");
        int escolha = lerInteiro("Sua escolha: ", 1, 2);
        int resultado = sorteio.nextInt(2) + 1;
        System.out.println("A moeda caiu em "
                + (resultado == 1 ? "Cara" : "Coroa") + ".");
        if (escolha == resultado) {
            System.out.println("Voce venceu, "
                    + jogadores.get(posicao).apelido + "!");
        } else {
            System.out.println("O computador venceu esta rodada.");
        }
        registrarPartida(posicao);
    }

    private static void pedraPapelTesoura() {
        int posicao = escolherJogador();
        if (posicao == -1) return;

        titulo("PEDRA, PAPEL E TESOURA");
        System.out.println("1 - Pedra\n2 - Papel\n3 - Tesoura");
        int escolha = lerInteiro("Sua escolha: ", 1, 3);
        int computador = sorteio.nextInt(3) + 1;
        String[] opcoes = {"", "Pedra", "Papel", "Tesoura"};
        System.out.println("Voce: " + opcoes[escolha]);
        System.out.println("Computador: " + opcoes[computador]);

        if (escolha == computador) {
            System.out.println("Empate!");
        } else if ((escolha == 1 && computador == 3)
                || (escolha == 2 && computador == 1)
                || (escolha == 3 && computador == 2)) {
            System.out.println("Voce venceu, "
                    + jogadores.get(posicao).apelido + "!");
        } else {
            System.out.println("O computador venceu.");
        }
        registrarPartida(posicao);
    }

    private static boolean ehPar(int numero) {
        return numero % 2 == 0;
    }

    private static void parOuImpar() {
        int posicao = escolherJogador();
        if (posicao == -1) return;

        titulo("PAR OU IMPAR");
        System.out.println("1 - Par\n2 - Impar");
        int escolha = lerInteiro("Sua escolha: ", 1, 2);
        int numero = lerInteiro("Escolha um numero de 0 a 10: ", 0, 10);
        int numeroComputador = sorteio.nextInt(11);
        int soma = numero + numeroComputador;
        System.out.println("Voce escolheu " + numero
                + " e o computador escolheu " + numeroComputador + ".");
        System.out.println("Soma: " + soma + " - "
                + (ehPar(soma) ? "Par" : "Impar"));
        if ((ehPar(soma) && escolha == 1)
                || (!ehPar(soma) && escolha == 2)) {
            System.out.println("Voce venceu, "
                    + jogadores.get(posicao).apelido + "!");
        } else {
            System.out.println("O computador venceu.");
        }
        registrarPartida(posicao);
    }

    private static boolean podeJogar(Carta carta, Carta topo) {
        return carta.cor == topo.cor || carta.numero == topo.numero;
    }

    private static void mostrarCarta(Carta carta) {
        System.out.print(CORES[carta.cor] + " " + carta.numero);
    }

    private static void uno() {
        int posicao = escolherJogador();
        if (posicao == -1) return;

        ArrayList<Carta> baralho = new ArrayList<>();
        ArrayList<Carta> mao = new ArrayList<>();
        ArrayList<Carta> computador = new ArrayList<>();

        for (int cor = 0; cor < 4; cor++) {
            for (int numero = 0; numero <= 9; numero++) {
                baralho.add(new Carta(cor, numero));
            }
        }
        Collections.shuffle(baralho, sorteio);

        for (int i = 0; i < 5; i++) {
            mao.add(baralho.remove(baralho.size() - 1));
            computador.add(baralho.remove(baralho.size() - 1));
        }
        Carta topo = baralho.remove(baralho.size() - 1);

        titulo("UNO SIMPLIFICADO");
        System.out.println("Combine a cor ou o numero da carta do topo.");
        int rodadas = 0;
        boolean saiu = false;

        while (!mao.isEmpty() && !computador.isEmpty()
                && rodadas < 20 && !baralho.isEmpty()) {
            System.out.print("\nCarta no topo: ");
            mostrarCarta(topo);
            System.out.println("\nSuas cartas:");
            for (int i = 0; i < mao.size(); i++) {
                System.out.print((i + 1) + " - ");
                mostrarCarta(mao.get(i));
                if (podeJogar(mao.get(i), topo)) {
                    System.out.print(" [pode jogar]");
                }
                System.out.println();
            }

            int escolha = lerInteiro("Carta (0 compra, -1 sai): ",
                    -1, mao.size());
            if (escolha == -1) {
                System.out.println("Voce saiu do UNO.");
                saiu = true;
                break;
            }

            if (escolha == 0) {
                mao.add(baralho.remove(baralho.size() - 1));
                System.out.println("Voce comprou uma carta.");
                Carta comprada = mao.get(mao.size() - 1);
                if (podeJogar(comprada, topo)) {
                    int jogar = lerInteiro("1 jogar / 0 guardar: ", 0, 1);
                    if (jogar == 1) {
                        topo = mao.remove(mao.size() - 1);
                    }
                }
            } else if (podeJogar(mao.get(escolha - 1), topo)) {
                topo = mao.remove(escolha - 1);
            } else {
                System.out.println("Essa carta nao pode ser jogada.");
                continue;
            }

            if (mao.isEmpty()) break;

            int posComputador = -1;
            for (int i = 0; i < computador.size(); i++) {
                if (podeJogar(computador.get(i), topo)) {
                    posComputador = i;
                    break;
                }
            }
            if (posComputador != -1) {
                topo = computador.remove(posComputador);
                System.out.println("O computador jogou uma carta.");
            } else if (!baralho.isEmpty()) {
                computador.add(baralho.remove(baralho.size() - 1));
                System.out.println("O computador comprou uma carta.");
            }
            rodadas++;
        }

        if (saiu) return;
        if (mao.isEmpty()) {
            System.out.println("Voce venceu o UNO, "
                    + jogadores.get(posicao).apelido + "!");
        } else if (computador.isEmpty()) {
            System.out.println("O computador venceu o UNO.");
        } else {
            System.out.println("A partida terminou empatada.");
        }
        registrarPartida(posicao);
    }

    private static void ranking() {
        titulo("RANKING DE JOGADORES");
        if (jogadores.size() == 0) {
            System.out.println("Nenhum jogador cadastrado.");
            return;
        }
        ArrayList<Jogador> ordem = new ArrayList<>(jogadores);
        ordem.sort(Comparator.comparingInt(
                (Jogador jogador) -> jogador.partidas).reversed());
        for (int i = 0; i < ordem.size(); i++) {
            Jogador jogador = ordem.get(i);
            System.out.println((i + 1) + ". " + jogador.apelido
                    + " - " + jogador.partidas + " partida(s)");
        }
    }

    private static void mostrarMenu() {
        titulo("FLIPERAMA EM JAVA");
        System.out.println("Desenvolvido por: " + DONO);
        System.out.println("[1] Adivinhe o Numero");
        System.out.println("[2] Cadastrar jogador");
        System.out.println("[3] Listar jogadores");
        System.out.println("[4] Excluir jogador");
        System.out.println("[5] Cara ou Coroa");
        System.out.println("[6] UNO simplificado");
        System.out.println("[7] Pedra, Papel e Tesoura");
        System.out.println("[8] Alterar apelido");
        System.out.println("[9] Par ou Impar");
        System.out.println("[10] Ranking");
        System.out.println("[0] Salvar e sair");
        linha();
    }

    public static void main(String[] args) {
        carregar();
        int opcao;
        do {
            mostrarMenu();
            opcao = lerInteiro("Sua escolha: ", 0, 10);
            switch (opcao) {
                case 1:
                    adivinhe();
                    break;
                case 2:
                    cadastrar();
                    break;
                case 3:
                    listar();
                    break;
                case 4:
                    excluir();
                    break;
                case 5:
                    caraOuCoroa();
                    break;
                case 6:
                    uno();
                    break;
                case 7:
                    pedraPapelTesoura();
                    break;
                case 8:
                    alterar();
                    break;
                case 9:
                    parOuImpar();
                    break;
                case 10:
                    ranking();
                    break;
                case 0:
                    salvar();
                    System.out.println("Dados salvos. Ate a proxima!");
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }
            if (opcao != 0) {
                salvar();
                System.out.println();
            }
        } while (opcao != 0);
    }
}
