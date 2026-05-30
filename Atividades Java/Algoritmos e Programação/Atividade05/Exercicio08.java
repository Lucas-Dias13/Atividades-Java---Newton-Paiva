import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {

        char[] letras = new char[10];
        int contador = 0;

        Scanner ler = new Scanner(System.in);
        for (int i = 0; i < letras.length; i++) {
            System.out.println("\nDigite o caractere " + (i + 1));
            letras[i] = ler.next().toLowerCase().charAt(0);
            if (letras[i] == 'a' || letras[i] == 'e' || letras[i] == 'i' || letras[i] == 'o' || letras[i] == 'u') {
                contador++;
            }
        }
        System.out.println("\nHá " + contador + " vogais no vetor.");
    }
}
