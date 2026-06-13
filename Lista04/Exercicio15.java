import java.util.Scanner;

public class Exercicio15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[3][3];
        int pares = 0;
        
        System.out.println("Preencha a matriz 3x3:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Posição [" + i + "][" + j + "]: ");
                m[i][j] = sc.nextInt();
                if (m[i][j] % 2 == 0) pares++;
            }
        }
        
        System.out.println("A matriz possui " + pares + " número(s) par(es).");
        sc.close();
    }
}