import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {

        int num1, num2, soma;
        Scanner ler = new Scanner(System.in);
        System.out.println("Digite o primeiro número inteiro");
        num1 = ler.nextInt();
        System.out.println("Digite o segundo número inteiro");
        num2 = ler.nextInt();

        soma = num1 + num2;

        System.out.println("A soma dos números digitados será: " + soma);

    }
}
