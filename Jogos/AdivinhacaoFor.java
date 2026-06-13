import java.util.Scanner;

public class AdivinhacaoFor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int secreto = (int) (Math.random() * 100) + 1;
        int maxTentativas = 10;
        boolean acertou = false;

        System.out.println("=== ADIVINHAÇÃO (Versão FOR) ===");
        
        for (int i = 1; i <= maxTentativas; i++) {
            System.out.print("Tentativa " + i + "/" + maxTentativas + ". Seu palpite (1-100): ");
            int palpite = sc.nextInt();

            if (palpite < 1 || palpite > 100) {
                System.out.println("Entrada fora do intervalo! Perdeu uma tentativa.");
                continue;
            }

            if (palpite == secreto) {
                System.out.println("Você acertou!");
                acertou = true;
                break;
            } else if (palpite > secreto) {
                System.out.println("O número secreto é menor!");
            } else {
                System.out.println("O número secreto é maior!");
            }
        }

        if (!acertou) {
            System.out.println("Que pena, você perdeu. O número secreto era: " + secreto);
        }
        sc.close();
    }
}