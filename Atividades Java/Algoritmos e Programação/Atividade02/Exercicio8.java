import java.util.Scanner;

public class Exercicio8 {
    public static void main(String[] args) {

        double prestacao, acrescimo, desconto, prejuizo;

        Scanner ler = new Scanner(System.in);
        System.out.println("Qual o valor da prestação?");
        prestacao = ler.nextDouble();
        acrescimo = prestacao + prestacao * 0.15;
        desconto = acrescimo - acrescimo * 0.15;
        prejuizo = acrescimo - desconto;

        System.out.println("O valor final a ser pago será de " + desconto + " reais, resultando em um prejuizo de " + prejuizo + " reais");

    }
}
