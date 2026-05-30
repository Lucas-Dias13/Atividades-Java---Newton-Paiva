import java.util.Scanner;

public class Exercicio14 {
    public static void main(String[] args) {

        char letra1, letra2;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite a letra 'A'");
        letra1 = ler.next().charAt(0);
        System.out.println("Digite a letra 'R'");
        letra2 = ler.next().charAt(0);

        System.out.printf("%c%c%c%c%c", letra1, letra2, letra1, letra2, letra1);

    }
}
