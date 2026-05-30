import java.util.Scanner;

public class Exercicio17 {
    public static void main(String[] args) {

        double salario, inss = 0, desconto = 0, salarioFinal;

        Scanner ler = new Scanner(System.in);
        System.out.println("Qual o valor de salário recebido?");
        salario = ler.nextDouble();

        if (salario <= 1100)
        {
            inss = 0.075;
            desconto = salario * inss;
            salarioFinal = salario - desconto;
        }
        else if (salario >= 1100.01 && salario <= 2203.48)
        {
            inss = 0.09;
            desconto = salario * inss;
            salarioFinal = salario - desconto;
        }
        else if (salario >= 2203.49 && salario <= 3305.22)
        {
            inss = 0.12;
            desconto = salario * inss;
            salarioFinal = salario - desconto;
        }
        else
        {
            inss = 0.14;
            desconto = salario * inss;
            salarioFinal = salario - desconto;
        }

        System.out.printf("O valor de desconto do INSS será de R$%.2f e o salário final será de R$%.2f\n", desconto, salarioFinal);

    }
}
