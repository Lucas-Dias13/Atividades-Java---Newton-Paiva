import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {

        double num1, num2, multiplicacao;
        Scanner ler = new Scanner(System.in);
        System.out.println("Digite o primeiro número real");
        num1 = ler.nextDouble();
        System.out.println("Digite o segundo número real");
        num2 = ler.nextDouble();

        multiplicacao = num1 * num2;

        System.out.println("A multiplicação dos dois números reais será: " + multiplicacao);

    }
}
