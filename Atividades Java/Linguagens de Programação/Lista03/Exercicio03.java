import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int num[] = new int[50];
        int posicao1, posicao2;
        double razao;

        for(int i = 0; i < num.length; i++) {
            System.out.println("Digite o " + (i + 1) + "º número inteiro");
            num[i] = ler.nextInt();
        }
        System.out.println("\nEscolha uma posição do vetor(1 a 50).");
        posicao1 = ler.nextInt();
        System.out.println("Escolha outra posição do vetor(1 a 50), que irá dividir a primeira.");
        posicao2 = ler.nextInt();
        if(posicao2 == 0) {
            System.out.println("\nErro! Não é possivel dividir por 0.");;
        } else {
            razao = (double) num[posicao1 - 1] / num[posicao2 - 1];
            System.out.printf("\nO resultado da divisão entre as duas posições escolhidas é: %.2f", razao);
        }
    }
}
