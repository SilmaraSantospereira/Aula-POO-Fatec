import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = new int[10];
        int count = 0;
        
        for (int i = 0; i < v.length; i++) {
            System.out.print("Preencha o array (número " + (i + 1) + "): ");
            v[i] = sc.nextInt();
        }
        
        System.out.print("Qual valor deseja contar quantas vezes aparece? ");
        int x = sc.nextInt();
        
        for (int i = 0; i < v.length; i++) {
            if (v[i] == x) count++;
        }
        
        System.out.println("O valor aparece " + count + " vez(es).");
        sc.close();
    }
}