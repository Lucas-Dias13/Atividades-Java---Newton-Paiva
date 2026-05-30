import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {

        int valorPositivo = 0, valorNegativo = 0, contagemPositiva = 0, contagemNegativa = 0, mediaPositiva, mediaNegativa;
        Scanner ler = new Scanner(System.in);

        for (int i = 0; i < 5; i++) {
            System.out.println("\nDigite o " + (i + 1) + "º número inteiro, não podendo ser zero.");
            int valor = ler.nextInt();
            if (valor == 0) {
                System.out.println("O número zero não pode ser considerado!");
                i--;
            }
            else {
                if (valor > 0) {
                    valorPositivo += valor;
                    contagemPositiva++;
                }
                else if (valor < 0) {
                    valorNegativo += valor;
                    contagemNegativa++;
                }
            }
        }

        if (contagemPositiva == 0) {
            contagemPositiva = 1;
        }

        if (contagemNegativa == 0) {
            contagemNegativa = 1;
        }

        mediaPositiva = valorPositivo / contagemPositiva;
        mediaNegativa = valorNegativo / contagemNegativa;

        System.out.println("\nA média dos valores positivos será: " + mediaPositiva);
        System.out.println("A média dos valores negativos será: " + mediaNegativa);
    }
}