import java.util.Random;

public class Exercicio01 {
    public static void main(String[] args) {
        Random random = new Random();
        int vetor1[] = new int[10];
        int vetor2[] = new int[10];
        double vetorMedia[] = new double[10];

        System.out.println("Primeiro vetor:");
        for(int i = 0; i < vetor1.length; i++) {
            vetor1[i] = random.nextInt(100);
            System.out.print(vetor1[i] + " ");
        }
        System.out.println("\n\nSegundo vetor:");
        for(int i = 0; i < vetor2.length; i++) {
            vetor2[i] = random.nextInt(100);
            System.out.print(vetor2[i] + " ");
        }
        System.out.println("\n\nMédia das posições dos dois vetores:");
        for(int i = 0; i < vetorMedia.length; i++) {
            vetorMedia[i] = (double)(vetor1[i] + vetor2[i]) / 2;
            System.out.print(vetorMedia[i] + " ");
        }
    }
}