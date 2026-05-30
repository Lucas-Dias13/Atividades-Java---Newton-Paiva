import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {

        double vetor1[] = new double[20];
        double vetor2[] = new double[20];
        double resultado[] = new double[20];

        Scanner ler = new Scanner(System.in);
        System.out.println("\nDigite os valores do primeiro vetor.");
        for (int i = 0; i < 20; i++) {
            System.out.println((i + 1) + "º valor:");
            vetor1[i] = ler.nextDouble();
        }
        System.out.println("\nDigite os valores do segundo vetor.");
        for (int i = 0; i < 20; i++) {
            System.out.println((i + 1) + "º valor:");
            vetor2[i] = ler.nextDouble();
        }
        int esquerda = 9;
        int direita = 10;
        for (int i = 0; i < 20; i++) {
            if (i % 2 == 0) {
                if (esquerda >= 0) {
                    resultado[esquerda] = vetor1[esquerda] * (1 / vetor2[esquerda]);
                    esquerda--;
                }
            }
            else if (direita < 20) {
                resultado[direita] = vetor1[direita] * (1 / vetor2[direita]);
                direita++;
            }
        }
        System.out.println("\nResultados do produto do primeiro vetor pelo inverso do segundo vetor:");
        for (int i = 0; i < 20; i++) {
            System.out.printf("resultado[%d]: %.2f\n", i, resultado[i]);
        }
    }
}
