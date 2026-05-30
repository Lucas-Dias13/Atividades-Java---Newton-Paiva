import java.util.Scanner;

public class Exercicio16 {
    public static void main(String[] args) {

        double deposito, juros, porcentagem1, porcentagem2, porcentagem3, renda1, renda2, renda3, total1, total2, total3;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite o valor do depósito");
        deposito = ler.nextDouble();
        System.out.println("Digite quantos porcento o juros rende ao mês");
        juros = ler.nextDouble();

        porcentagem1 = juros / 100;
        renda1 = deposito * porcentagem1;
        total1 = deposito + renda1;
        porcentagem2 = total1 * (juros / 100);
        renda2 = renda1 + porcentagem2;
        total2 = deposito + renda2;
        porcentagem3 = total2 * (juros / 100);
        renda3 = renda2 + porcentagem3;
        total3 = deposito + renda3;

        System.out.printf("Em um mês irá render R$%.2f e o valor total será de R$%.2f\n", renda1, total1);
        System.out.printf("Em dois meses irá render R$%.2f e o valor total será de R$%.2f\n", renda2, total2);
        System.out.printf("Em três meses irá render R$%.2f e o valor total será de R$%.2f\n", renda3, total3);

    }
}
