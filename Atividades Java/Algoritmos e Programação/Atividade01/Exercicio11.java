import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {

        double num, raiz;
        Scanner ler = new Scanner(System.in);
        System.out.println("Digite um número real");
        num = ler.nextDouble();

        raiz = Math.sqrt(num);

        System.out.println("A raiz quadrada do número real digitado é: " + raiz);

    }
}
