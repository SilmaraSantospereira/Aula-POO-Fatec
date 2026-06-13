import java.util.Scanner;

public class DesafioLista4DiagonalSecundaria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[3][3];
        int soma = 0;
        
        System.out.println("Digite os valores da matriz 3x3:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                m[i][j] = sc.nextInt();
            }
        }
        
        for (int i = 0; i < 3; i++) {
            soma += m[i][2 - i];
        }
        
        System.out.println("Soma da diagonal secundária: " + soma);
        sc.close();
    }
}