
package View;

import Model.Tabuleiro;

public class TelaTabuleiro {

    public void mostrarTabuleiroJogador(Tabuleiro tabuleiro) {
        System.out.println("\n========== SEU TABULEIRO ==========");
        tabuleiro.exibir(true);
    }

    public void mostrarTabuleiroInimigo(Tabuleiro tabuleiro) {
        System.out.println("\n======= TABULEIRO DO INIMIGO =======");
        tabuleiro.exibir(false);
    }

}
