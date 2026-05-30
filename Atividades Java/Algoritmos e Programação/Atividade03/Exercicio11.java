import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {

        double salario, reajuste = 0;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite o seu salário");
        salario = ler.nextDouble();

        if (salario < 500)
        {
            reajuste = salario * 1.15;
        }
        else if (salario >= 500 && salario <= 1000)
        {
            reajuste = salario * 1.10;
        }
        else if (salario > 1000)
        {
            reajuste = salario * 1.05;
        }

        System.out.printf("Seu salário será R$%.2f após o reajuste\n", reajuste);

    }
}
