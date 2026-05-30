import java.util.Scanner;

public class Exercicio13 {
    public static void main(String[] args) {

        int a, b, c;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite o primeiro número");
        a = ler.nextInt();
        System.out.println("Digite o segundo número");
        b = ler.nextInt();

        if (a == b)
        {
            c = a + b;
            System.out.println("O valor do primeiro número foi " + a + ", o valor do segundo número foi " + b + " e a soma deles será " + c);
        }
        else
        {
            c = a * b;
            System.out.println("O valor do primeiro número foi " + a + ", o valor do segundo número foi " + b + " e a multiplicação deles será " + c);
        }

    }
}
