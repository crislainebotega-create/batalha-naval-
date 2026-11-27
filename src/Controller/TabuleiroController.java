
package Controller;

import Model.Tabuleiro;
import Model.Jogada;

public class TabuleiroController {

    private Tabuleiro tabuleiro;

    public TabuleiroController(Tabuleiro tabuleiro) {
        this.tabuleiro = tabuleiro;
    }

    public Jogada realizarAtaque(int linha, int coluna) {

        int resultado = tabuleiro.receberAtaque(linha, coluna);

        if (resultado == -1) {
            return null;
        }

        boolean acertou = resultado == 1;

        return new Jogada(linha, coluna, acertou);
    }

    public boolean verificarVitoria() {
        return tabuleiro.todosNaviosDestruidos();
    }

    public void exibirTabuleiro(boolean mostrarNavios) {
        tabuleiro.exibir(mostrarNavios);
    }
}
