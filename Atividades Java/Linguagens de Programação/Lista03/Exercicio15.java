import java.util.Scanner;

public class Exercicio15 {
    public static int soma(int numero) {
        if(numero == 0) {
            return 0;
        }
        return numero + soma(numero - 1);
    }

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int num;

        System.out.println("\nInforme o número que deseja verificar a soma dos elementos até ele:");
        num = ler.nextInt();
        System.out.println("\nA soma dos elementos até o número " + num + " é: " + soma(num));
    }
}
