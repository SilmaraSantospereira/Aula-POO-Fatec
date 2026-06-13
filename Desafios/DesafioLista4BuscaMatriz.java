import java.util.Scanner;

public class DesafioLista4BuscaMatriz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[5][5];
        
        System.out.println("Digite os valores da matriz 5x5:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                m[i][j] = sc.nextInt();
            }
        }
        
        System.out.print("Digite o número para buscar: ");
        int x = sc.nextInt();
        boolean encontrado = false;
        
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (m[i][j] == x) {
                    System.out.println("Encontrado na Linha: " + i + ", Coluna: " + j);
                    encontrado = true;
                }
            }
        }
        
        if(!encontrado) {
             System.out.println("O número não está na matriz.");
        }
        sc.close();
    }
}