import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {

        double num1, num2, num3;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite o primeiro número");
        num1 = ler.nextDouble();
        System.out.println("Digite o segundo número, diferente do primeiro");
        num2 = ler.nextDouble();
        System.out.println("Digite o terceiro número, diferente do segundo e do primeiro");
        num3 = ler.nextDouble();

        if (num1 > num2 && num2 > num3)
        {
            System.out.println("A sequência dos números digitados, em ordem crescente, será: " + num3 + ", " + num2 + " e " + num1);
        }
        else if (num1 > num3 && num3 > num2)
        {
            System.out.println("A sequência dos números digitados, em ordem crescente, será: " + num2 + ", " + num3 + " e " + num1);
        }
        else if (num2 > num1 && num1 > num3)
        {
            System.out.println("A sequência dos números digitados, em ordem crescente, será: " + num3 + ", " + num1 + " e " + num2);
        }
        else if (num2 > num3 && num3 > num1)
        {
            System.out.println("A sequência dos números digitados, em ordem crescente, será: " + num1 + ", " + num3 + " e " + num2);
        }
        else if (num3 > num1 && num1 > num2)
        {
            System.out.println("A sequência dos números digitados, em ordem crescente, será: " + num2 + ", " + num1 + " e " + num3);
        }
        else if (num3 > num2 && num2 > num1)
        {
            System.out.println("A sequência dos números digitados, em ordem crescente, será: " + num1 + ", " + num2 + " e " + num3);
        }
        else
        {
            System.out.println("Algum número está se repetindo, digite novamente mas com números dierentes entre eles");
        }

    }
}
