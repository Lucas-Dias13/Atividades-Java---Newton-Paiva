import java.util.Scanner;
import java.util.InputMismatchException;

public class Exercicio02 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double numero;

        try {
            System.out.println("Digite um número qualquer.");
            numero = ler.nextDouble();
            System.out.println("Número digitado: " + numero);
        } catch(InputMismatchException e) {
            System.out.println("Erro! Somente números são válidos!");
        }
    }
}
