import java.util.Scanner;

public class Exercicio05 {
    static public void main(String[] args) {

        double soma = 0, media = 0;
        Scanner ler = new Scanner(System.in);

        for (int i = 0; i < 5; i++) {
            System.out.println("\nDigite o " + (i + 1) + "º número real:");
            double numero = ler.nextDouble();
            soma += numero;
            media = soma / (i + 1);
            double dobro = numero * 2;
            System.out.println("o dobro do número digitado: " + dobro);
        }

        System.out.printf("\nA soma total dos números digitados será: %.2f\n", soma);
        System.out.printf("A média de todos os números digitados será: %.2f\n", media);
    }
}