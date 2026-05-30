import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {

        double num1, num2;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite o primeiro número");
        num1 = ler.nextDouble();
        System.out.println("Digite o segundo número");
        num2 = ler.nextDouble();

        if (num1 > num2)
        {
            System.out.println("O número " + num1 + " é maior que o número " + num2);
        }
        else
        {
            System.out.println("O número " + num2 + " é maior que o número " + num1);
        }

    }
}
