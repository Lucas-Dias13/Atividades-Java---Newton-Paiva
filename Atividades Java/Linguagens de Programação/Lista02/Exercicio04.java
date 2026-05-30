import java.util.Scanner;

public class Exercicio04 {
    public static int encontrar(int[] array, int indice) {
        if(indice == array.length - 1) {
            return array[indice];
        }
        int maior = encontrar(array, indice + 1);
        return Math.max(array[indice], maior);
    }

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int tamanho;

        System.out.println("\nDefina o tamanho do array: ");
        tamanho = ler.nextInt();
        int numeros[] = new int[tamanho];
        System.out.println("\nDigite os " + tamanho + " número(s) que estarão dentro do array, um por vez");
        for(int i = 0; i < tamanho; i++) {
            numeros[i] = ler.nextInt();
        }
        System.out.println("\nO maior número digitado dentro do array, é o: " + encontrar(numeros, 0));
    }
}
