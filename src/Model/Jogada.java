
package Model;

public class Jogada {

    private int linha;
    private int coluna;
    private boolean acertou;

    public Jogada(int linha, int coluna, boolean acertou) {
        this.linha = linha;
        this.coluna = coluna;
        this.acertou = acertou;
    }

    public int getLinha() {
        return linha;
    }

    public int getColuna() {
        return coluna;
    }

    public boolean isAcertou() {
        return acertou;
    }
}
