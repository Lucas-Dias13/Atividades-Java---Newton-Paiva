import java.util.Scanner;

public class Exercicio01 {
    public static int soma(int numero) {
        if(numero == 0) {
            return 0;
        }
        return numero % 10 + soma(numero / 10);
    }

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int num;

        System.out.println("\nDigite um número inteiro: ");
        num = ler.nextInt();
        System.out.println("\nA soma dos digitos do numero " + num + " será: " + soma(num));
    }
}