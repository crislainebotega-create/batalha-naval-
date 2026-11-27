
package Model;

public class Partida {

    private Jogador jogador;
    private Jogador computador;
    private Jogador vencedor;
    private boolean finalizada;

    public Partida(Jogador jogador, Jogador computador) {

        this.jogador = jogador;
        this.computador = computador;
        this.vencedor = null;
        this.finalizada = false;
    }

    public Jogador getJogador() {
        return jogador;
    }

    public Jogador getComputador() {
        return computador;
    }

    public Jogador getVencedor() {
        return vencedor;
    }

    public boolean isFinalizada() {
        return finalizada;
    }

    public void finalizar(Jogador vencedor) {

        this.vencedor = vencedor;
        this.finalizada = true;
    }
}
