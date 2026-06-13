import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = new int[10];
        int soma = 0;
        
        for (int i = 0; i < v.length; i++) {
            System.out.print("Digite o " + (i + 1) + "º número para somar: ");
            v[i] = sc.nextInt();
            soma += v[i];
        }
        
        System.out.println("A soma de todos os elementos é: " + soma);
        sc.close();
    }
}