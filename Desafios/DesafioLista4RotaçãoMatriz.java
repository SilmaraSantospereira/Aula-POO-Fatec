import java.util.Scanner;

public class DesafioLista4RotaçãoMatriz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[3][3];
        int[][] r = new int[3][3];
        
        System.out.println("Digite os valores da matriz 3x3:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                m[i][j] = sc.nextInt();
            }
        }
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                // Rotacionar 90 graus para a direita
                r[j][2 - i] = m[i][j];
            }
        }
        
        System.out.println("Matriz rotacionada 90 graus:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(r[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}