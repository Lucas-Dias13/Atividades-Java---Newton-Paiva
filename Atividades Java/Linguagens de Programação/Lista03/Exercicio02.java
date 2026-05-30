import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int num[] = new int[20];
        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;
        int vetorMaior = 0;
        int vetorMenor = 0;

        for(int i = 0; i < num.length; i++) {
            System.out.println("Digite o " + (i + 1) + "º número inteiro");
            num[i] = ler.nextInt();
        }
        for(int i = 0; i < num.length; i++) {
            if(num[i] > maior) {
                maior = num[i];
                vetorMaior = i;
            }
            if(num[i] < menor) {
                menor = num[i];
                vetorMenor = i;
            }
        }
        System.out.println("\nO maior valor digitado foi o " + maior + ", encontrado na posição " + vetorMaior + " do vetor.");
        System.out.println("O menor valor digitado foi o " + menor + ", encontrado na posição " + vetorMenor + " do vetor.");
    }
}
