import java.util.Scanner;

public class Exercicio19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[3][3];
        boolean identidade = true;
        
        System.out.println("Preencha a matriz 3x3:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Posição [" + i + "][" + j + "]: ");
                m[i][j] = sc.nextInt();
            }
        }
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (i == j && m[i][j] != 1) identidade = false;
                if (i != j && m[i][j] != 0) identidade = false;
            }
        }
        
        System.out.println("É uma matriz identidade? " + identidade);
        sc.close();
    }
}