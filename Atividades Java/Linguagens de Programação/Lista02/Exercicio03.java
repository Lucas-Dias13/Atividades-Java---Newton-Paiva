import java.util.Scanner;

public class Exercicio03 {
    public static String inverter(String inversao) {
        if(inversao.length() <= 1) {
            return inversao;
        }
        return inversao.charAt(inversao.length() - 1) + inverter(inversao.substring(0, inversao.length() - 1));
    }

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        String palavra;

        System.out.println("\nEscreva a palavra que será invertida: ");
        palavra = ler.next();
        System.out.println("\nA palavra " + palavra + " invertida ficará assim: " + inverter(palavra));
    }
}