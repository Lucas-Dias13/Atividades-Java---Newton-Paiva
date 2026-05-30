public class Exercicio03 {
    public static void main(String[] args) {

        int[] numeros = {67, 75, 69, 86, 84, 2};
        int soma = 0;

        for (int i = 0; i < numeros.length; i++) {
            soma += numeros[i];
        }

        System.out.println("\nA soma dos elementos do vetor será de: " + soma);
    }
}
