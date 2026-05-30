import java.util.Scanner;

public class Exercicio19 {
    public static void main(String[] args){

        char tipo;
        double litros, gasolina = 6.4, alcool = 4.6, valor;

        Scanner ler = new Scanner(System.in);
        System.out.println("Qual o número de litros vendidos?");
        litros = ler.nextDouble();
        System.out.println("Qual o tipo de combustível vendido? (Digite A para álcool e G para gasolina)");
        tipo = ler.next().charAt(0);

        switch (tipo)
        {
            case 'A':
                if (litros <= 20)
                {
                    valor = (litros * alcool) - (litros * alcool * 0.03);
                    System.out.printf("Valor a ser pago: R$%.2f\n", valor);
                }
                else
                {
                    valor = (litros * alcool) - (litros * alcool * 0.05);
                    System.out.printf("Valor a ser pago: R$%.2f\n", valor);
                }
                break;
            case 'G':
                if (litros <= 20)
                {
                    valor = (litros * gasolina) - (litros * gasolina * 0.04);
                    System.out.printf("Valor a ser pago: R$%.2f\n", valor);
                }
                else
                {
                    valor = (litros * gasolina) - (litros * gasolina * 0.06);
                    System.out.printf("Valor a ser pago: R$%.2f\n", valor);
                }
                break;
            default:
                System.out.println("Tipo de combustível inválido.");
                break;
        }

    }
}
