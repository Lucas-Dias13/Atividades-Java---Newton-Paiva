import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {

        double num;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite um número");
        num = ler.nextDouble();

        if (num % 2 == 0)
        {
            System.out.println("Este número é par.");
        }
        else
        {
            System.out.println("Este número é impar.");
        }

    }
}
