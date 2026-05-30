import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {

        String[] descricao = new String[10];
        double[] precos = new double[10];

        Scanner ler = new Scanner(System.in);
        for (int i = 0; i < 10; i++) {
            System.out.println("\nDigite a descrição do " + (i + 1) + "º produto:");
            descricao[i] = ler.next();
            System.out.println("\nDigite o preço do " + (i + 1) + "º produto:");
            precos[i] = ler.nextDouble();
        }
        System.out.println("\nDigite um número que irá representar, em porcentagem, qual será o aumento no valor dos produtos.");
        double aumento = ler.nextDouble();
        for (int i = 0; i < precos.length; i++) {
            precos[i] += precos[i] * (aumento / 100);
        }
        System.out.println("\nDescrições e preços atualizados dos produtos:");
        for (int i = 0; i < 10; i++) {
            System.out.printf("\n%dº: %s. \nValor: R$%.2f\n", i + 1, descricao[i], precos[i]);
        }
    }
}
