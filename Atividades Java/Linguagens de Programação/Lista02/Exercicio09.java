import java.util.Scanner;

public class Exercicio09 {
    public static int soma(int numeros) {
        if(numeros == 0) {
            return 0;
        }
        return numeros + soma(numeros - 1);
    }

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int naturais;

        System.out.println("\nDigite qual será o último número natural da soma:");
        naturais = ler.nextInt();
        System.out.println("\nA soma dos " + naturais + " números naturais será: " + soma(naturais));
    }
}
