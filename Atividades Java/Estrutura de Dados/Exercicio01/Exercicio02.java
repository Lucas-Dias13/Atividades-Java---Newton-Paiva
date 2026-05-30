import java.util.Random;

public class Exercicio02 {
    public static void main(String[] args) {
        Random random = new Random();
        int vetor[] = new int[100];
        int novoVetor[] = new int[50];
        int menorNumero = Integer.MAX_VALUE;
        int indiceMenor = -1;
        int soma = 0;

        for(int i = 0; i < vetor.length; i++) {
            vetor[i] = random.nextInt(101);
            soma += vetor[i];
            if(vetor[i] < menorNumero) {
                menorNumero = vetor[i];
                indiceMenor = i;
            }
            if(i < vetor.length / 2) {
                novoVetor[i] = vetor[i] + vetor[vetor.length - 1 - i];
            }
        }
        System.out.println("O menor valor percorrido foi " + menorNumero + " no indice [" + indiceMenor + "]");
        System.out.println("A soma dos números percorrido foi: " + soma);
        System.out.println("Novo vetor e valores das suas posições:");
        for(int i = 0; i < novoVetor.length; i++) {
            System.out.print(novoVetor[i] + " ");
        }
    }
}
