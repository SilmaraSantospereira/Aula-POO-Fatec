import java.util.Scanner;

public class JogoDaVelha {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] tabuleiro = new char[3][3];
        inicializarTabuleiro(tabuleiro);
        
        char jogadorAtual = 'X';
        boolean jogoAtivo = true;
        int jogadas = 0;

        System.out.println("=== JOGO DA VELHA ===");

        while (jogoAtivo) {
            imprimirTabuleiro(tabuleiro);
            System.out.println("Vez do jogador " + jogadorAtual);
            
            lerJogada(sc, tabuleiro, jogadorAtual);
            jogadas++;

            if (verificarVitoria(tabuleiro, jogadorAtual)) {
                imprimirTabuleiro(tabuleiro);
                System.out.println("Parabéns! O jogador " + jogadorAtual + " venceu!");
                jogoAtivo = false;
            } else if (jogadas == 9) {
                imprimirTabuleiro(tabuleiro);
                System.out.println("Deu velha! O jogo empatou.");
                jogoAtivo = false;
            } else {
                // Altera o jogador
                jogadorAtual = (jogadorAtual == 'X') ? 'O' : 'X';
            }
        }
        sc.close();
    }

    public static void inicializarTabuleiro(char[][] tab) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tab[i][j] = '-';
            }
        }
    }

    public static void imprimirTabuleiro(char[][] tab) {
        System.out.println("\n  1 2 3");
        for (int i = 0; i < 3; i++) {
            System.out.print((i + 1) + " ");
            for (int j = 0; j < 3; j++) {
                System.out.print(tab[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void lerJogada(Scanner sc, char[][] tab, char jogador) {
        boolean jogadaValida = false;
        while (!jogadaValida) {
            System.out.print("Digite a linha (1-3): ");
            int linha = sc.nextInt() - 1;
            System.out.print("Digite a coluna (1-3): ");
            int coluna = sc.nextInt() - 1;

            if (linha >= 0 && linha < 3 && coluna >= 0 && coluna < 3) {
                if (tab[linha][coluna] == '-') {
                    tab[linha][coluna] = jogador;
                    jogadaValida = true;
                } else {
                    System.out.println("Casa já ocupada! Tente novamente.");
                }
            } else {
                System.out.println("Posição inválida! Use números de 1 a 3.");
            }
        }
    }

    public static boolean verificarVitoria(char[][] tab, char j) {
        // Verifica linhas e colunas
        for (int i = 0; i < 3; i++) {
            if ((tab[i][0] == j && tab[i][1] == j && tab[i][2] == j) || 
                (tab[0][i] == j && tab[1][i] == j && tab[2][i] == j)) {
                return true;
            }
        }
        // Verifica diagonais
        if ((tab[0][0] == j && tab[1][1] == j && tab[2][2] == j) || 
            (tab[0][2] == j && tab[1][1] == j && tab[2][0] == j)) {
            return true;
        }
        return false;
    }
}