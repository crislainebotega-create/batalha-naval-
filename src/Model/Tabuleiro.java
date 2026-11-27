
package Model;

import java.util.ArrayList;
import java.util.Random;

public class Tabuleiro {

    private final int tamanho = 10;

    private Navio[][] posicoes;
    private boolean[][] ataques;
    private ArrayList<Navio> navios;

    private Random random = new Random();

    public Tabuleiro() {

        posicoes = new Navio[tamanho][tamanho];
        ataques = new boolean[tamanho][tamanho];
        navios = new ArrayList<>();

    }

    public void posicionarNavios() {

        navios.clear();

        navios.add(new Navio("Navio 1", 3));
        navios.add(new Navio("Navio 2", 3));
        navios.add(new Navio("Navio 3", 3));

        for (Navio navio : navios) {

            boolean posicionado = false;

            while (!posicionado) {

                int linha = random.nextInt(tamanho);
                int coluna = random.nextInt(tamanho);

                boolean horizontal = random.nextBoolean();

                if (podePosicionar(linha, coluna,
                        navio.getTamanho(), horizontal)) {

                    for (int i = 0; i < navio.getTamanho(); i++) {

                        if (horizontal) {
                            posicoes[linha][coluna + i] = navio;
                        } else {
                            posicoes[linha + i][coluna] = navio;
                        }

                    }

                    posicionado = true;
                }
            }
        }
    }

    private boolean podePosicionar(int linha, int coluna,
            int tamanhoNavio, boolean horizontal) {

        for (int i = 0; i < tamanhoNavio; i++) {

            int novaLinha = linha;
            int novaColuna = coluna;

            if (horizontal) {
                novaColuna += i;
            } else {
                novaLinha += i;
            }

            if (novaLinha >= tamanho || novaColuna >= tamanho) {
                return false;
            }

            if (posicoes[novaLinha][novaColuna] != null) {
                return false;
            }
        }

        return true;
    }

    public int receberAtaque(int linha, int coluna) {

        if (linha < 0 || linha >= tamanho ||
                coluna < 0 || coluna >= tamanho) {
            return -1;
        }

        if (ataques[linha][coluna]) {
            return -1;
        }

        ataques[linha][coluna] = true;

        if (posicoes[linha][coluna] != null) {

            Navio navio = posicoes[linha][coluna];

            navio.registrarAcerto();

            return 1;
        }

        return 0;
    }

    public void exibir(boolean mostrarNavios) {

        System.out.print("   ");

        for (int i = 0; i < tamanho; i++) {
            System.out.printf("%2d ", i);
        }

        System.out.println();

        for (int linha = 0; linha < tamanho; linha++) {

            System.out.printf("%2d ", linha);

            for (int coluna = 0; coluna < tamanho; coluna++) {

                if (ataques[linha][coluna]) {

                    if (posicoes[linha][coluna] != null) {
                        System.out.print(" X ");
                    } else {
                        System.out.print(" O ");
                    }

                } else if (mostrarNavios &&
                        posicoes[linha][coluna] != null) {

                    System.out.print(" N ");

                } else {

                    System.out.print(" - ");
                }
            }

            System.out.println();
        }

        System.out.println("\nLegenda:");
        System.out.println("N = Navio");
        System.out.println("X = Acerto");
        System.out.println("O = Erro");
        System.out.println("- = Agua");
    }

    public boolean todosNaviosDestruidos() {

        for (Navio navio : navios) {

            if (!navio.estaDestruido()) {
                return false;
            }
        }

        return true;
    }

    public int getTamanho() {
        return tamanho;
    }
}
