import java.util.Scanner;
import java.util.Random;

public class CofreMisterioso {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        
        // Dica de estrutura do professor
        boolean continuar = true;

        while (continuar) {
            int max = 50;
            int secreto = 1 + random.nextInt(max);
            boolean acertou = false;

            System.out.println("\nBem-vindo ao Cofre Misterioso!");

            // for para controlar as 5 tentativas
            for (int tent = 5; tent > 0; tent--) {
                System.out.print("Tentativa " + (6 - tent) + "/5. Seu palpite: ");
                
                // Validar entrada não numérica (evita erro com letras)
                while (!sc.hasNextInt()) {
                    System.out.print("Entrada inválida! Por favor, digite um número: ");
                    sc.next(); // Consome a entrada incorreta
                }
                
                int palpite = sc.nextInt();

                if (palpite == secreto) {
                    System.out.println("Acertou! Cofre aberto. Codigo: " + secreto);
                    acertou = true;
                    break;
                } else if (palpite > secreto) {
                    System.out.println("O código é MENOR. Restam " + (tent - 1) + " tentativas.");
                } else {
                    System.out.println("O código é MAIOR. Restam " + (tent - 1) + " tentativas.");
                }
            }

            if (!acertou) {
                System.out.println("Tentativas esgotadas! O código secreto era: " + secreto);
            }

            String resposta;
            // do-while para validar a resposta de jogar novamente
            do {
                System.out.print("Deseja jogar novamente? (s/n): ");
                resposta = sc.next().toLowerCase();
            } while (!resposta.equals("s") && !resposta.equals("n"));

            if (resposta.equals("n")) {
                continuar = false;
                System.out.println("Fim da linha. Até a próxima!");
            }
        }
        
        sc.close();
    }
}