import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {

        boolean VorF;
        Scanner ler = new Scanner(System.in);
        System.out.println("Digite um valor booleano (true ou false)");
        VorF = ler.nextBoolean();

        System.out.println("O valor digitado é: " + VorF);

    }
}
