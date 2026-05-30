import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {

        int num1;
        double num2, soma;
        Scanner ler = new Scanner(System.in);
        System.out.println("Digite um número inteiro");
        num1 = ler.nextInt();
        System.out.println("Digite um número real");
        num2 = ler.nextDouble();

        soma = num1 + num2;

        System.out.println("A soma dos dois números digitados será: " + soma);

    }
}
