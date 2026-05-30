import java.util.Scanner;

public class Exercicio17 {
    public static int fibonacci(int numero) {
        if(numero == 0) {
            return 0;
        } else if(numero == 1) {
            return 1;
        }
        return fibonacci(numero - 1) + fibonacci(numero - 2);
    }

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int num;

        System.out.println("\nDigite o número de fibonacci que deseja verificar:");
        num = ler.nextInt();
        System.out.println("\nO " + num + "º termo da sequência de fibonacci é: " + fibonacci(num));
    }
}
