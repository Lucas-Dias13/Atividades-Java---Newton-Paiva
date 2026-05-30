import java.util.Scanner;

public class Exercicio05 {
    public static int calculo(int[] array, int indice) {
        if(indice == array.length) {
            return 0;
        }
        return array[indice] + calculo(array, indice + 1);
    }

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int tamanho;

        System.out.println("\nDigite quantos números terá o array:");
        tamanho = ler.nextInt();
        int numeros[] = new int[tamanho];
        System.out.println("\nDigite quais números estará dentro do vetor de " + tamanho + " posições, um por vez.");
        for(int i = 0; i < tamanho; i++) {
            numeros[i] = ler.nextInt();
        }
        System.out.println("\nA soma de todos os elementos do array, será: " + calculo(numeros, 0));
    }
}
