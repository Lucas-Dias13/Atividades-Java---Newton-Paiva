import java.util.Arrays;
import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {

        int[] numeros = new int[10];
        int[] resultado = new int[10];

        Scanner ler = new Scanner(System.in);
        for (int i = 0; i < 10; i++) {
            System.out.println("\nDigite o " + (i + 1) + "º número inteiro:");
            numeros[i] = ler.nextInt();
            resultado[i] = numeros[i];
        }
        Arrays.sort(resultado);
        System.out.println("\nVetor original:");
        for (int i = 0; i < 10; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println();
        System.out.println("\nVetor com os números ordenados:");
        for (int i = 0; i < 10; i++) {
            System.out.print(resultado[i] + " ");
        }
        System.out.println();
    }
}
