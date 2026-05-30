import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {

        char letra1, letra2, letra3, letra4, letra5;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite a primeira letra");
        letra1 = ler.next().charAt(0);
        System.out.println("Digite a segunda letra");
        letra2 = ler.next().charAt(0);
        System.out.println("Digite a terceira letra");
        letra3 = ler.next().charAt(0);
        System.out.println("Digite a quarta letra");
        letra4 = ler.next().charAt(0);
        System.out.println("Digite a quinta letra");
        letra5 = ler.next().charAt(0);

        System.out.println("A primeira letra digitada foi: " + letra1);
        System.out.println("A segunda letra digitada foi: " + letra2);
        System.out.println("A terceira letra digitada foi: " + letra3);
        System.out.println("A quarta letra digitada foi: " + letra4);
        System.out.println("A quinta letra digitada foi: " + letra5);
        System.out.println("Todas as letras digitadas formam a seguinte sequência: " + letra1 + letra2 + letra3 + letra4 + letra5);

    }
}
