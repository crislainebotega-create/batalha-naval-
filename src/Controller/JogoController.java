
package Controller;

import java.util.Scanner;

import Model.Jogada;
import Model.Jogador;
import Model.Partida;
import Model.Tabuleiro;
import View.TelaTabuleiro;
import View.TelaMensagem;
import View.TelaResultado;

public class JogoController {

    private Scanner scanner = new Scanner(System.in);

    private Jogador jogador;
    private Jogador computador;
    private Partida partida;

    private TabuleiroController controleJogador;
    private JogadorController controleComputador;

    private TelaTabuleiro telaTabuleiro;
    private TelaMensagem telaMensagem;
    private TelaResultado telaResultado;

    public JogoController() {

        // Cria os jogadores
        jogador = new Jogador("Jogador");
        computador = new Jogador("Computador");

        // Cria os tabuleiros
        jogador.setTabuleiro(new Tabuleiro());
        computador.setTabuleiro(new Tabuleiro());

        // Posiciona os navios
        jogador.getTabuleiro().posicionarNavios();
        computador.getTabuleiro().posicionarNavios();

        // Cria a partida
        partida = new Partida(jogador, computador);

        // Inicializa os controladores
        controleJogador = new TabuleiroController(
                computador.getTabuleiro()
        );

        controleComputador = new JogadorController();

        // Inicializa as telas
        telaTabuleiro = new TelaTabuleiro();
        telaMensagem = new TelaMensagem();
        telaResultado = new TelaResultado();
    }

    public void iniciarJogo() {

        System.out.println("\n===== BATALHA NAVAL =====");
        System.out.println("Jogador contra Computador");

        while (!partida.isFinalizada()) {

            // Turno do jogador
            System.out.println("\n========== SUA VEZ ==========");

            telaTabuleiro.mostrarTabuleiroJogador(
                    jogador.getTabuleiro()
            );

            telaTabuleiro.mostrarTabuleiroInimigo(
                    computador.getTabuleiro()
            );

            Jogada jogada = null;

            while (jogada == null) {

                int linha = lerCoordenada(
                        "Digite a linha (0 a 9): "
                );

                int coluna = lerCoordenada(
                        "Digite a coluna (0 a 9): "
                );

                jogada = controleJogador.realizarAtaque(
                        linha, coluna
                );

                if (jogada == null) {
                    System.out.println(
                            "Posicao ja atacada! Escolha outra."
                    );
                }
            }

            if (jogada.isAcertou()) {
                telaMensagem.mostrarAcerto();
            } else {
                telaMensagem.mostrarErro();
            }

            // Verifica se o jogador venceu
            if (controleJogador.verificarVitoria()) {

                partida.finalizar(jogador);
                break;
            }

            // Turno do computador
            System.out.println("\n===== VEZ DO COMPUTADOR =====");

            Jogada ataque = controleComputador.ataqueComputador(
                    jogador.getTabuleiro()
            );

            telaMensagem.mostrarAtaqueComputador(
                    ataque.getLinha(),
                    ataque.getColuna()
            );

            if (ataque.isAcertou()) {
                System.out.println(
                        "O computador acertou seu navio!"
                );
            } else {
                System.out.println(
                        "O computador errou!"
                );
            }

            System.out.println("\nSeu tabuleiro atualizado:");

            telaTabuleiro.mostrarTabuleiroJogador(
                    jogador.getTabuleiro()
            );

            // Verifica se o computador venceu
            if (jogador.getTabuleiro().todosNaviosDestruidos()) {

                partida.finalizar(computador);
            }
        }

        // Mostra o resultado final
        telaResultado.mostrarResultado(
                partida.getVencedor() == jogador
        );
    }

    // Valida as coordenadas digitadas
    private int lerCoordenada(String mensagem) {

        int valor;

        while (true) {

            System.out.print(mensagem);

            if (scanner.hasNextInt()) {

                valor = scanner.nextInt();

                if (valor >= 0 && valor <= 9) {
                    return valor;
                }

                System.out.println(
                        "Digite um numero entre 0 e 9!"
                );

            } else {

                System.out.println(
                        "Entrada invalida! Digite apenas numeros."
                );

                scanner.next();
            }
        }
    }
}
