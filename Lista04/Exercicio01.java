import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = new int[5];
        
        for (int i = 0; i < v.length; i++) {
            System.out.print("Digite um número para o array: ");
            v[i] = sc.nextInt();
        }
        
        System.out.println("Valores digitados:");
        for (int i = 0; i < v.length; i++) {
            System.out.println(v[i]);
        }
        
        sc.close();
    }
}