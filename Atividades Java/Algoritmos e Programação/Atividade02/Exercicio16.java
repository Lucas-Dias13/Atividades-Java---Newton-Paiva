import java.util.Scanner;

public class Exercicio16 {
    public static void main(String[] args) {

        int num1, num2, resto;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite o primeiro número");
        num1 = ler.nextInt();
        System.out.println("Digite o segundo número");
        num2 = ler.nextInt();
        resto = num1 % num2;

        System.out.println("Os números digitados foram o " + num1 + " e o " + num2 + ". O resto da divisão do primeiro número pelo segundo será " + resto);

    }
}
