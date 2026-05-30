import java.util.Scanner;

public class Exercicio07 {
    public static int mdc(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);

        if(b == 0) {
            return a;
        }
        return mdc(b, a % b);
    }

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int numero1, numero2;

        System.out.println("\nEscolha o primeiro número:");
        numero1 = ler.nextInt();
        System.out.println("\nEscolha o segundo número:");
        numero2 = ler.nextInt();
        System.out.println("\nO MDC do número " + numero1 + " e do número " + numero2 + " é: " + mdc(numero1, numero2));
    }
}
