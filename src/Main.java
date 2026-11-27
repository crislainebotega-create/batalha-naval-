
import java.util.Scanner;

import Controller.JogoController;
import View.TelaInicial;

public class Main {

    public static void main(String[] args) {

        TelaInicial tela = new TelaInicial();

        int opcao;

        do {

            opcao = tela.exibirMenu();

            switch (opcao) {

                case 1:
                    JogoController jogo = new JogoController();
                    jogo.iniciarJogo();
                    break;

                case 2:
                    System.out.println("\nObrigado por jogar Batalha Naval!");
                    System.out.println("Ate a proxima!");
                    break;

                default:
                    System.out.println("\nOpcao invalida!");
            }

        } while (opcao != 2);
    }
}
