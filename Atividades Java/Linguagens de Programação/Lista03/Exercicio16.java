import java.util.Scanner;

public class Exercicio16 {
    public static int fatorial(int numero) {
        if(numero == 1) {
            return 1;
        }
        return numero * fatorial(numero - 1);
    }

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int num;

        System.out.println("\nEscolha um número para fazer o fatorial:");
        num = ler.nextInt();
        System.out.println("\nO fatorial do número " + num + " é: " + fatorial(num));
    }
}
