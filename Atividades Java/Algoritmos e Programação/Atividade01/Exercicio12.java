import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args) {

        int num;
        char letra;
        Scanner ler = new Scanner(System.in);
        System.out.println("Digite um número inteiro");
        num = ler.nextInt();
        System.out.println("Digite uma letra");
        letra = ler.next().charAt(0);

        System.out.printf("O número digitado foi o %d e o caractere foi o %c", num, letra);

    }
}
