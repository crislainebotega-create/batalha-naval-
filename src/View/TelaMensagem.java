
package View;

public class TelaMensagem {

    public void mostrarAcerto() {
        System.out.println("\n*** BOA! VOCE ACERTOU UM NAVIO! ***");
    }

    public void mostrarErro() {
        System.out.println("\nVoce errou! Tente novamente na proxima rodada.");
    }

    public void mostrarAtaqueComputador(int linha, int coluna) {

        System.out.println("\nO computador atacou:");
        System.out.println("Linha: " + linha);
        System.out.println("Coluna: " + coluna);
    }

    public void mostrarVitoria() {
        System.out.println("\n================================");
        System.out.println("       PARABENS! VOCE VENCEU!");
        System.out.println("================================");
    }

    public void mostrarDerrota() {
        System.out.println("\n================================");
        System.out.println("       O COMPUTADOR VENCEU!");
        System.out.println("================================");
    }
}
