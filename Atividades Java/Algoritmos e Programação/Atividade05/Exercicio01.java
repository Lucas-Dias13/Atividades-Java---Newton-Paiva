public class Exercicio01 {
    public static void main(String[] args) {

        int[] numeros = {7, 13, 19, 25, 31, 37, 43, 49, 55, 61};

        System.out.println("\nElementos em ordem direta:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println();
        System.out.println("\nElementos em ordem inversa:");
        for (int i = numeros.length - 1; i >= 0; i--) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println();
    }
}