import java.util.Scanner;

public class Exercicio22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[3][3];
        boolean valido = true;
        
        System.out.println("Preencha o sudoku 3x3:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Posição [" + i + "][" + j + "]: ");
                m[i][j] = sc.nextInt();
            }
        }
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                for (int x = 0; x < 3; x++) {
                    for (int y = 0; y < 3; y++) {
                        if ((i != x || j != y) && m[i][j] == m[x][y]) {
                            valido = false;
                        }
                    }
                }
            }
        }
        
        System.out.println("Sudoku Válido (sem repetição)? " + valido);
        sc.close();
    }
}