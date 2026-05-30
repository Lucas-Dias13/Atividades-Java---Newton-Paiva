import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {

        double num, quad;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite um número");
        num = ler.nextDouble();
        quad = Math.pow(num, 2);

        System.out.printf("O quadrado do número digitado será: " + quad);

    }
}