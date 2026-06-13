import java.util.Scanner;

public class DesafioLista4SudokuSimplif {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[3][3];
        boolean valido = true;
        
        System.out.println("Digite os valores do mini-sudoku 3x3:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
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
        
        if(valido) {
            System.out.println("Sudoku Válido (Sem repetições)");
        } else {
            System.out.println("Sudoku Inválido (Existem repetições)");
        }
        sc.close();
    }
}