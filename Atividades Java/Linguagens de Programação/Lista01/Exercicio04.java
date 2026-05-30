import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double num[] = new double[100];

        System.out.print("\nDigite o primeiro número do vetor: ");
        num[0] = ler.nextDouble();

        for(int i = 1; i < num.length; i++) {
            num[i] = num[i - 1] / 2;
        }

        System.out.println("\nOs valores do vetor serão:");
        for(int i = 0; i < num.length; i++) {
            System.out.printf("%.2f\n", num[i]);
        }
    }
}