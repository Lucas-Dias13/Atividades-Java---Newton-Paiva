public class Exercicio05B {
    static int trocaOrdenacao1 = 0;
    static int trocaOrdenacao2 = 0;

    public static void main(String[] args) {
        int vetor[] = new int[100];

        for(int i = 0; i < vetor.length; i++) {
            vetor[i] = 100 - i;
        }
        int vetor1[] = vetor.clone();
        int vetor2[] = vetor.clone();
        algoritmo1(vetor1);
        algoritmo2(vetor2);
        System.out.println("\nNeste vetor, criado com números distribuidos em forma decrescente, foram gastas as seguintes trocas:");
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
