import java.util.Scanner;

public class Exercicio10 {
    public static String converter(int binario) {
        if(binario == 0) {
            return "0";
        }
        if(binario == 1) {
            return "1";
        }
        return converter(binario / 2) + (binario % 2);
    }

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int numero;

        System.out.println("\nDigite o número que deseja converter para binário:");
        numero = ler.nextInt();
        System.out.println("\nO número " + numero + " convertido para binário será: " + converter(numero));
    }
}
