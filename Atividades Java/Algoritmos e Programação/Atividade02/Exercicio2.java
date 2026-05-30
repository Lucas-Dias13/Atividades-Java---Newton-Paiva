import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {

        int quantidade;
        double preco, valorTotal;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite a quantidade do produto");
        quantidade = ler.nextInt();
        System.out.println("Digite o valor do produto");
        preco = ler.nextDouble();
        valorTotal = quantidade * preco;

        System.out.println("O valor de custo total dos produtos será de: " + valorTotal);

    }
}
