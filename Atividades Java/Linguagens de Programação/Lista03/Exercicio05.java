import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int num[] = new int[30];
        int soma = 0;

        for(int i = 0; i < num.length; i++) {
            System.out.println("Digite o " + (i + 1) + "º número inteiro");
            num[i] = ler.nextInt();
            if(num[i] % 5 == 0) {
                soma += num[i];
            }
        }
        System.out.println("\nA soma dos números múltiplos de 5 dentro do vetor é de: " + soma);
    }
}
