import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {

        char letra;
        Scanner ler = new Scanner(System.in);
        System.out.println("Digite um caractere");
        letra = ler.next().charAt(0);

        System.out.println("O caractere digitado foi: " + letra);

    }
}
