import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {

        double num1, num2, num3, num4;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite o primeiro número");
        num1 = ler.nextDouble();
        System.out.println("Digite o segundo número, que seja maior que o anterior");
        num2 = ler.nextDouble();

        if (num2 > num1)
        {
            System.out.println("Digite o terceiro número, que seja maior que o anterior");
            num3 = ler.nextDouble();
            if (num3 > num2)
            {
                System.out.println("Digite um quarto número qualquer, que não tenha sido digitado anteriormente");
                num4 = ler.nextDouble();
                if (num4 != num1 && num4 != num2 && num4 != num3)
                {
                    if (num4 > num3)
                    {
                        System.out.println("A ordem decrescente dos números digitados será: " + num4 + ", " + num3 + ", " + num2 + " e " + num1);
                    }
                    else if (num4 > num2 && num4 < num3)
                    {
                        System.out.println("A ordem decrescente dos números digitados será: " + num3 + ", " + num4 + ", " + num2 + " e " + num1);
                    }
                    else if (num4 > num1 && num4 < num2)
                    {
                        System.out.println("A ordem decrescente dos números digitados será: " + num3 + ", " + num2 + ", " + num4 + " e " + num1);
                    }
                    else if (num4 < num1)
                    {
                        System.out.println("A ordem decrescente dos números digitados será: " + num3 + ", " + num2 + ", " + num1 + " e " + num4);
                    }
                }
                else
                {
                    System.out.println("Algum número está se repetindo!");
                }
            }
            else
            {
                System.out.println("O terceiro número não foi maior que o segundo digitado");
            }
        }
        else
        {
            System.out.println("O segundo número não foi maior que o primeiro digitado");
        }

    }
}
