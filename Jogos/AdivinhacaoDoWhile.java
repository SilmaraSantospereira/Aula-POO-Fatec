import java.util.Scanner;

public class AdivinhacaoDoWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int secreto = (int) (Math.random() * 100) + 1;
        int tentativas = 10;
        boolean acertou = false;

        System.out.println("=== ADIVINHAÇÃO (Versão DO-WHILE) ===");

        do {
            System.out.print("Restam " + tentativas + " tentativas. Seu palpite (1-100): ");
            int palpite = sc.nextInt();

            if (palpite < 1 || palpite > 100) {
                System.out.println("Entrada fora do intervalo! Perdeu uma tentativa.");
            } else if (palpite == secreto) {
                System.out.println("Você acertou!");
                acertou = true;
            } else if (palpite > secreto) {
                System.out.println("O número secreto é menor!");
            } else {
                System.out.println("O número secreto é maior!");
            }
            
            tentativas--;
        } while (tentativas > 0 && !acertou);

        if (!acertou) {
            System.out.println("Game Over! O número secreto era: " + secreto);
        }
        sc.close();
    }
}