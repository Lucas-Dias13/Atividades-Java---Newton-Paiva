import java.util.Random;

public class Exercicio09 {
    public static void main(String[] args) {

        int[] numeros = new int[15];

        Random rand = new Random();
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = rand.nextInt(21) - 10;
        }
        System.out.println("\nVetor resultante dos 15 números aleatórios, gerados entre -10 e 10:");
        for (int vetor : numeros) {
            System.out.print(vetor + " ");
        }
        System.out.println();
    }
}
