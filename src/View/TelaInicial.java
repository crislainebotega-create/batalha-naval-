
package View;

import java.util.Scanner;

public class TelaInicial {

    private Scanner scanner = new Scanner(System.in);

    public int exibirMenu() {

        System.out.println("\n");
        System.out.println("================================");
        System.out.println("         BATALHA NAVAL");
        System.out.println("================================");
        System.out.println("       JOGADOR VS COMPUTADOR");
        System.out.println("--------------------------------");
        System.out.println("1 - Iniciar jogo");
        System.out.println("2 - Sair");
        System.out.println("--------------------------------");
        System.out.print("Escolha uma opcao: ");

        return scanner.nextInt();
    }
}
