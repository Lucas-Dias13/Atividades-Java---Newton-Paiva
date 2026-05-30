import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {

        int numeros[] = new int[20];
        int par = 0;

        Scanner ler = new Scanner(System.in);
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("\nDigite o " + (i + 1) + "º número inteiro:");
            numeros[i] = ler.nextInt();
            if (numeros[i] % 2 == 0) {
                par++;
            }
        }
        System.out.println("\nExistem " + par + " números pares dentro do vetor.");
    }
}
