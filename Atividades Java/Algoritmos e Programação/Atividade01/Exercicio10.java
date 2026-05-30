import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {

        int num, absoluto;
        Scanner ler = new Scanner(System.in);
        System.out.println("Digite um número inteiro");
        num = ler.nextInt();

        absoluto = Math.abs(num);

        System.out.println("O valor absoluto do número " + num + " é: " + absoluto);

    }
}
