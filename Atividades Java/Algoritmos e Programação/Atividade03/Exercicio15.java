import java.util.Scanner;

public class Exercicio15 {
    public static void main(String[] args) {

        int num1, num2, num3;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite o primeiro número");
        num1 = ler.nextInt();
        System.out.println("Digite o segundo número, diferente do primeiro");
        num2 = ler.nextInt();
        System.out.println("Digite o terceiro número, diferente dos anteriores");
        num3 = ler.nextInt();

        if (num1 != num2 && num2 != num3)
        {
            if (num1 > num2 && num2 > num3)
            {
                System.out.println("Os números digitados em ordem decrescente será: " + num1 + ", " + num2 + " e " + num3);
            }
            else if (num1 > num3 && num3 > num2)
            {
                System.out.println("Os números digitados em ordem decrescente será: " + num1 + ", " + num3 + " e " + num2);
            }
            else if (num2 > num1 && num1 > num3)
            {
                System.out.println("Os números digitados em ordem decrescente será: " + num2 + ", " + num1 + " e " + num3);
            }
            else if (num2 > num3 && num3 > num1)
            {
                System.out.println("Os números digitados em ordem decrescente será: " + num2 + ", " + num3 + " e " + num1);
            }
            else if (num3 > num1 && num1 > num2)
            {
                System.out.println("Os números digitados em ordem decrescente será: " + num3 + ", " + num1 + " e " + num2);
            }
            else if (num3 > num2 && num2 > num1)
            {
                System.out.println("Os números digitados em ordem decrescente será: " + num3 + ", " + num2 + " e " + num1);
            }
        }
        else
        {
            System.out.println("Algum número está se repetindo!");
        }

    }
}
