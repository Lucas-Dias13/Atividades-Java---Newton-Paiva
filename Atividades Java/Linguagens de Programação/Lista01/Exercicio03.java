import java.util.Scanner;

 class Exercicio03 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double num[] = new double[10];

        System.out.print("\nDigite o primeiro número do vetor: ");
        num[0] = ler.nextDouble();

        for(int i = 1; i < num.length; i++) {
            num[i] = num[i - 1] * 2;
        }

        System.out.println("\nMultiplicando o primeiro número do vetor por 2, subsequentemente, os valores serão:");
        for(int i = 0; i < num.length; i++) {
            System.out.printf("%.2f\n", num[i]);
        }
        System.out.println();
    }
}
