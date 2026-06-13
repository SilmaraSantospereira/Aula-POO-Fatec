import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] v = new double[6];
        double soma = 0;
        
        for (int i = 0; i < v.length; i++) {
            System.out.print("Digite o " + (i + 1) + "º número para a média: ");
            v[i] = sc.nextDouble();
            soma += v[i];
        }
        
        System.out.println("Média: " + (soma / 6));
        sc.close();
    }
}