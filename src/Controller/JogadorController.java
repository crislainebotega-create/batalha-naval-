
package Controller;

import java.util.Random;

import Model.Jogada;
import Model.Tabuleiro;

public class JogadorController {

    private Random random = new Random();

    public Jogada ataqueComputador(Tabuleiro tabuleiro) {

        int linha;
        int coluna;
        int resultado;

        do {

            linha = random.nextInt(10);
            coluna = random.nextInt(10);

            resultado = tabuleiro.receberAtaque(linha, coluna);

        } while (resultado == -1);

        boolean acertou = resultado == 1;

        return new Jogada(linha, coluna, acertou);
    }
}
