import java.util.Scanner;

public class Exercicio18 {
    public static int soma(int[] vetor, int indice) {
        if(indice == vetor.length) {
            return 0;
        }
        return vetor[indice] + soma(vetor, indice + 1);
    }

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int indice;

        System.out.println("\nDefina qual será o tamanho do vetor:");
        indice = ler.nextInt();
        int num[] = new int[indice];
        for(int i = 0; i < num.length; i++) {
            System.out.print("Digite o " + (i + 1) + "º número do vetor: ");
            num[i] = ler.nextInt();
        }
        System.out.println("\nA soma dos elementos do vetor será: " + soma(num, 0));
    }
}
