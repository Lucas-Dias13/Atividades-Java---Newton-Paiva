public class Exercicio02 {
    public static void main(String[] args) {

        double[] numeros = {3.82, -1.45, 7.23, -9.88, 0.51, 12.09, -4.63, 5.77, -0.39, 2.16};

        System.out.println("\nElementos em ordem direta:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.printf(numeros[i] + "  ");
        }
        System.out.println();
        System.out.println("\nElementos em ordem inversa:");
        for (int i = numeros.length - 1; i >= 0; i--) {
            System.out.printf(numeros[i] + "  ");
        }
        System.out.println();
    }
}
