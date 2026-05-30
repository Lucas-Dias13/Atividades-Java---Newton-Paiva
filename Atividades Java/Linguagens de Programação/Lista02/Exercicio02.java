import java.util.Scanner;

public class Exercicio02 {
    public static int potencia(int base, int expoente) {
        if(expoente == 0) {
            return 1;
        }
        return base * potencia(base, expoente - 1);
    }

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int numero, elevado;

        System.out.println("\nDigite o número da base: ");
        numero = ler.nextInt();
        System.out.println("\nDigite o número do expoente: ");
        elevado = ler.nextInt();
        System.out.println("\nA potencialização do número " + numero + ", com expoente " + elevado + ", é: " + potencia(numero, elevado));
    }
}
