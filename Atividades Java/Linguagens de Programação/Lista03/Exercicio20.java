import java.util.Scanner;

public class Exercicio20 {
    public static int maior(int[] vetor, int indice) {
        if(indice == vetor.length) {
            return Integer.MIN_VALUE;
        }
        int maior = maior(vetor, indice + 1);
        return Math.max(vetor[indice], maior);
    }

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int indice;
        System.out.println("Defina o tamanho do vetor:");
        indice = ler.nextInt();
        int num[] = new int[indice];
        for(int i = 0; i < num.length; i++) {
            System.out.print("Digite o " + (i + 1) + "º número do vetor: ");
            num[i] = ler.nextInt();
        }
        System.out.println("O maior número dentro do vetor será o: " + maior(num, 0));
    }
}
