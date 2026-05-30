import java.util.Scanner;

public class Exercicio06 {
    public static boolean palindromo(String palavra) {
        palavra = palavra.toLowerCase();

        if(palavra.length() < 2) {
            return true;
        }
        if(palavra.charAt(0) == palavra.charAt(palavra.length() - 1)) {
            return palindromo(palavra.substring(1, palavra.length() - 1));
        }

        return false;
    }

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        String verificar;

        System.out.println("\nEscreva a palavra que queira verificar se é um palíndromo:");
        verificar = ler.next();
        if(palindromo(verificar)) {
            System.out.println("\nA palavra é um palíndromo!");
        } else {
            System.out.println("\nA palavra não é um palíndromo!");
        }
    }
}
