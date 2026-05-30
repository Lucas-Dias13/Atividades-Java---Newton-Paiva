import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {

        int i = 0;
        Scanner ler = new Scanner(System.in);

        while (i < 3) {
            System.out.println("\nDigite o nome do " + (i + 1) + "º país.");
            String pais = ler.next();
            System.out.println("Quantas medalhas de ouro o país tem?");
            int ouro = ler.nextInt();
            System.out.println("Quantas medalhas de prata o país tem?");
            int prata = ler.nextInt();
            System.out.println("Quantas medalhas de bronze o país tem?");
            int bronze = ler.nextInt();
            int pontos = (ouro * 3) + (prata * 2) + bronze;
            System.out.println("\nA classificação olímpica do(a) " + pais + " é de " + pontos + " pontos");

            i++;
        }
    }
}
