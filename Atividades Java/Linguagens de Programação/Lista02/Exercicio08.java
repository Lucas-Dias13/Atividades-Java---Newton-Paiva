import java.util.Scanner;

public class Exercicio08 {
    public static int contagem(int[] array,int indice) {
        if(indice == array.length) {
            return 0;
        }
        int par = (array[indice] % 2 == 0) ? 1 : 0;
        return par + contagem(array, indice + 1);
    }

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int tamanho;

        System.out.println("\nDigite o tamanho que terá o vetor:");
        tamanho = ler.nextInt();
        int numeros[] = new int[tamanho];
        System.out.println("\nDigite os números que estará dentro do vetor de " + tamanho + " posições, um por vez.");
        for(int i = 0; i < tamanho; i++) {
            numeros[i] = ler.nextInt();
        }
        System.out.println("\nDentro do vetor, contém " + contagem(numeros, 0) + " número(s) pares");
    }
}
