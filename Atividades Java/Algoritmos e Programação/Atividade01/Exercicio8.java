import java.util.Scanner;

public class Exercicio8 {
    public static void main(String[] args) {

        char letra;
        int num;
        Scanner ler = new Scanner(System.in);
        System.out.println("Digite uma caractere");
        letra = ler.next().charAt(0);
        System.out.println("Digite um número inteiro");
        num = ler.nextInt();

        System.out.println("O caractere digitado foi: " + letra);
        System.out.println("O número digitado foi: " + num);

    }
}
