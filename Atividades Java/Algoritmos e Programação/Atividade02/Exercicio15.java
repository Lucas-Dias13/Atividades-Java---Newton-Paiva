import java.util.Scanner;

public class Exercicio15 {
    public static void main(String[] args) {

        int num1, num2, num3, soma, produto;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite o primeiro número inteiro");
        num1 = ler.nextInt();
        System.out.println("Digite o segundo número inteiro");
        num2 = ler.nextInt();
        System.out.println("Digite o terceiro número inteiro");
        num3 = ler.nextInt();
        soma = num1 + num2 + num3;
        produto = num1 * num2 * num3;

        System.out.println("A soma dos números será: " + soma);
        System.out.println("");
        System.out.println("O produto dos números será: " + produto);

    }
}
