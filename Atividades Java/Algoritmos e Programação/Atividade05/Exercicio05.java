public class Exercicio05 {
    public static void main(String[] args) {

        int[] numeros = {45, 16, 17, 65, 40, 99, 1, 50, 64, 23, 14, 22};

        System.out.println("\nOs números pares do vetor são:");
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                System.out.printf(numeros[i] + " ");
            }
        }
        System.out.println();
    }
}
