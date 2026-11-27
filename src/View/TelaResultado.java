
package View;

public class TelaResultado {

    public void mostrarResultado(boolean jogadorVenceu) {

        System.out.println("\n========== RESULTADO ==========");

        if (jogadorVenceu) {
            System.out.println("VITORIA DO JOGADOR!");
        } else {
            System.out.println("VITORIA DO COMPUTADOR!");
        }

        System.out.println("===============================");
        System.out.println("Obrigado por jogar Batalha Naval!");
    }
}
