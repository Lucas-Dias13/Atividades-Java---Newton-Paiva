import java.util.Scanner;

public class Exercicio13 {
    public static void main(String[] args) {

        double num1, num2, num3, num4, num5, soma, media;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite o primeiro número");
        num1 = ler.nextDouble();
        System.out.println("Digite o segundo número");
        num2 = ler.nextDouble();
        System.out.println("Digite o terceiro número");
        num3 = ler.nextDouble();
        System.out.println("Digite o quarto número");
        num4 = ler.nextDouble();
        System.out.println("Digite o quinto número");
        num5 = ler.nextDouble();
        soma = num1 + num2 + num3 + num4 + num5;
        media = soma / 5;

        System.out.println("O resultado da soma dos cinco números escritos será " + soma + " e a média desses números será " + media);

    }
}
