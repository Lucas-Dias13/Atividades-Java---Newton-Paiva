import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {

        int i = 0;
        Scanner ler = new Scanner(System.in);

        System.out.println("\nDigite o número imaginado.");
        int numero = ler.nextInt();
        System.out.println("\nTente acertar o número imaginado, chute um número.");
        int chute = ler.nextInt();

        if (chute == numero) {
            System.out.println("Acertou de primeira, parabéns!");
        }
        else {
            while (chute != numero) {
                if (chute > numero) {
                    System.out.println("\nO chute foi alto! Tente de novo.");
                    chute = ler.nextInt();
                    i++;
                }
                else if (chute < numero) {
                    System.out.println("\nO chute foi baixo! Tente de novo.");
                    chute = ler.nextInt();
                    i++;
                }
            }
        }

        if (chute == numero) {
            System.out.println("\nParabéns! Você acertou o número em " + i + " tentativas.");
        }
    }
}
