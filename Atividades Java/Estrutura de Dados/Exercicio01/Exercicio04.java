import java.util.Scanner;
import java.util.Random;

public class Exercicio04 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        Random random = new Random();
        int valor;
        int vetor[] = new int[10];
        int aux = 0;

        System.out.println("Digite o valor que deseja encontrar:");
        valor = ler.nextInt();
        System.out.println("Valores do vetor:");
        for(int i = 0; i < vetor.length; i++) {
            vetor[i] = random.nextInt(10);
            System.out.print(vetor[i] + " ");
        }
        for(int i = 0; i < vetor.length; i++) {
            for(int j = 0; j < vetor.length - 1; j++) {
                if(vetor[j] > vetor[j + 1]) {
                    aux = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = aux;
                }
            }
        }
        int resultado = buscaBinaria(vetor, valor);
        if(resultado == -1) {
            System.out.println("\nO valor digitado não está presente no vetor!");
        } else {
            System.out.println("\nO valor " + valor + " foi encontrado no vetor!");
        }
    }

    public static int buscaBinaria(int[] vetor, int valorBuscado) {
        int inicio = 0;
        int fim = vetor.length - 1;

        while(inicio <= fim) {
            int meio = (inicio + fim) / 2;
            if(vetor[meio] == valorBuscado) {
                return meio;
            } else if(vetor[meio] < valorBuscado) {
                inicio = meio + 1;
            } else {
                fim = meio - 1;
            }
        }
        return -1;
    }
}
