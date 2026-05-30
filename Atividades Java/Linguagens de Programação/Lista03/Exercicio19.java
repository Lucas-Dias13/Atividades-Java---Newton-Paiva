import java.util.Scanner;

public class Exercicio19 {
    public static int pares(int[] vetor, int indice) {
        if(indice == vetor.length) {
            return 0;
        }
        if(vetor[indice] % 2 == 0) {
            return pares(vetor, indice + 1) + 1;
        } else {
            return pares(vetor, indice + 1) + 0;
        }
    }

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int indice;

        System.out.println("\nDefina o tamanho do vetor:");
        indice = ler.nextInt();
        int num[] = new int[indice];
        for(int i = 0; i < num.length; i++) {
            System.out.print("Digite o " + (i + 1) + "º número do vetor: ");
            num[i] = ler.nextInt();
        }
        System.out.println("\nO vetor possui " + pares(num, 0) + " números pares.");
    }
}
