import java.util.Scanner;

public class Exercicio20 {
    public static void main(String[] args) {

        double nota1, nota2, nota3, media;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite sua primeira nota");
        nota1 = ler.nextDouble();
        System.out.println("Digite sua segunda nota");
        nota2 = ler.nextDouble();
        System.out.println("Digite sua terceira nota");
        nota3 = ler.nextDouble();
        media = (nota1 + nota2 + nota3) / 3;

        System.out.println("A média das suas notas é: " + media);

    }
}
