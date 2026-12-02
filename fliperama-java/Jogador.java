/*
 * Disciplina: 2026-PCAP
 * Projeto: Fliperama em Java - MeuApp v5.0
 * DONO: Rafael Glinski de Oliveira
 *
 * Representa um jogador cadastrado no fliperama.
 */
public class Jogador {
    String apelido;
    int partidas;

    public Jogador(String apelido, int partidas) {
        this.apelido = apelido;
        this.partidas = partidas;
    }

    public void registrarPartida() {
        partidas++;
    }

    public void trocarApelido(String novoApelido) {
        apelido = novoApelido;
    }
}
