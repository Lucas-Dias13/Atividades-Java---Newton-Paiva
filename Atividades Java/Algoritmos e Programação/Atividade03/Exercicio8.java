import java.util.Scanner;

public class Exercicio8 {
    public static void main(String[] args) {

        double num;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite um número");
        num = ler.nextDouble();

        if (num > 0)
        {
            System.out.println("O númmero digitado é positivo.");
        }
        else if (num < 0)
        {
            System.out.println("O número digitado é negativo.");
        }
        else
        {
            System.out.println("Zero é um número neutro.");
        }

    }
}
