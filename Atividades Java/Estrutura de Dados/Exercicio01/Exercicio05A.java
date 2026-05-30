import java.util.Random;

public class Exercicio05A {
    static int trocaOrdenacao1 = 0;
    static int trocaOrdenacao2 = 0;

    public static void main(String[] args) {
        Random random = new Random();
        int vetor[] = new int[100];

        for(int i = 0; i < vetor.length; i++) {
            vetor[i] = i + 1;
        }
        for(int i = 0; i < vetor.length; i++) {
            int j = random.nextInt(100);
            int aux = vetor[i];
            vetor[i] = vetor[j];
            vetor[j] = aux;
        }
        int vetor1[] = vetor.clone();
        int vetor2[] = vetor.clone();
        algoritmo1(vetor1);
        algoritmo2(vetor2);
        System.out.println("\nNeste vetor, criado com números aleatoriamente distribuidos, foram gastas as seguintes trocas:");
        System.out.println("Primeira ordenação: " + trocaOrdenacao1 + " trocas.");
        System.out.println("Segunda ordenação: " + trocaOrdenacao2 + " trocas.");
    }

    public static void algoritmo1(int[] vetor) {
        for(int i = 0; i < vetor.length; i++) {
            for(int j = 0; j < vetor.length - 1; j++) {
                if(vetor[j] > vetor[j + 1]) {
                    int aux = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = aux;
                    trocaOrdenacao1++;
                }
            }
        }
    }

    public static void algoritmo2(int[] vetor) {
        for(int i = 0; i < vetor.length; i++) {
            int menor = i;
            for(int j = i + 1; j < vetor.length; j++) {
                if(vetor[j] < vetor[menor]) {
                    menor = j;
                }
            }
            if(menor != i) {
                int aux = vetor[i];
                vetor[i] = vetor[menor];
                vetor[menor] = aux;
                trocaOrdenacao2++;
            }
        }
    }
}
