import java.util.Scanner;

public class Exercicio13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[3][3];
        int soma = 0;
        
        System.out.println("Preencha a matriz 3x3:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Posição [" + i + "][" + j + "]: ");
                m[i][j] = sc.nextInt();
            }
        }
        
        for (int i = 0; i < 3; i++) {
            soma += m[i][i];
        }
        
        System.out.println("A soma da diagonal principal é: " + soma);
        sc.close();
    }
}