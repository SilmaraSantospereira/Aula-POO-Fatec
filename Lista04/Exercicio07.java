import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = new int[10];
        boolean achou = false;
        
        for (int i = 0; i < v.length; i++) {
            System.out.print("Preencha o array (número " + (i + 1) + "): ");
            v[i] = sc.nextInt();
        }
        
        System.out.print("Qual valor você deseja buscar? ");
        int x = sc.nextInt();
        
        for (int i = 0; i < v.length; i++) {
            if (v[i] == x) {
                achou = true;
            }
        }
        
        System.out.println("O valor foi encontrado? " + achou);
        sc.close();
    }
}