
package Model;

public class Navio {

    private String nome;
    private int tamanho;
    private int acertos;

    public Navio(String nome, int tamanho) {
        this.nome = nome;
        this.tamanho = tamanho;
        this.acertos = 0;
    }

    public String getNome() {
        return nome;
    }

    public int getTamanho() {
        return tamanho;
    }

    public int getAcertos() {
        return acertos;
    }

    public void registrarAcerto() {
        if (acertos < tamanho) {
            acertos++;
        }
    }

    public boolean estaDestruido() {
        return acertos >= tamanho;
    }
}
