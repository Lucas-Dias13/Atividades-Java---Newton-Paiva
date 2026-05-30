import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {

        double codigo, quantidade, precoNota = 0, precoDesconto = 0;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite o código do produto comprado");
        codigo = ler.nextDouble();
        System.out.println("Digite a quantidade comprada do produto");
        quantidade = ler.nextDouble();

        if (codigo >= 1 && codigo <= 10)
        {
            precoNota = quantidade * 10;
            System.out.println("O preço unitário do produto é de R$10.00");
        }
        else if (codigo >= 11 && codigo <= 20)
        {
            precoNota = quantidade * 15;
            System.out.println("O preço unitário do produto é de R$15.00");
        }
        else if (codigo >= 21 && codigo <= 30)
        {
            precoNota = quantidade * 20;
            System.out.println("O preço unitário do produto é de R$20.00");
        }
        else if (codigo >= 31 && codigo <= 40)
        {
            precoNota = quantidade * 30;
            System.out.println("O preço unitário do produto é de R$30.00");
        }

        System.out.println("O valor total da nota está em R$" + precoNota);

        if (precoNota >= 10 && precoNota <= 250)
        {
           precoDesconto = precoNota * 0.95;
           System.out.println("Neste valor, é aplicado um desconto de 5%");
           System.out.println("Totalizando o valor de R$" + precoDesconto);
        }
        else if (precoNota > 250 && precoNota <= 500)
        {
            precoDesconto = precoNota * 0.90;
            System.out.println("Neste valor da nota, é aplicado um desconto de 10%");
            System.out.println("Totalizando o valor de R$" + precoDesconto);
        }
        else if (precoNota > 500)
        {
            precoDesconto = precoNota * 0.85;
            System.out.println("Neste valor da nota, é aplicado um desconto de 15%");
            System.out.println("Totalizando o valor de R$" + precoDesconto);
        }

    }
}
