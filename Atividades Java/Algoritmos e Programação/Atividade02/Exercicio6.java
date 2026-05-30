import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {

        double custoFabrica, distribuidor, impostos, total;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite o custo de fábrica do veículo");
        custoFabrica = ler.nextDouble();
        distribuidor = custoFabrica * 0.12;
        impostos = custoFabrica * 0.45;
        total = custoFabrica + distribuidor + impostos;

        System.out.println("O valor pago a distribuidora será de R$" + distribuidor + " o valor dos impostos será de R$" + impostos + " e o valor total cobrado ao consumidor será de R$" + total);

    }
}
