import java.util.Scanner;

public class Exercicio15 {
    public static void main(String[] args) {

        int idade, i = 0, faixa1 = 0, faixa2 = 0, faixa3 = 0, faixa4 = 0;
        Scanner ler = new Scanner(System.in);

        do {
            System.out.println("\nDigite a idade da " + (i + 1) + "º pessoa. (Digite -1 se desejar finalizar o programa)");
            idade = ler.nextInt();
            if (idade == -1) {
                System.out.println("\nPrograma finalizado.");
            }
            else if (idade >= 0 && idade <= 12) {
                faixa1++;
            }
            else if (idade >= 13 && idade <= 21) {
                faixa2++;
            }
            else if (idade >= 22 && idade <= 60) {
                faixa3++;
            }
            else if (idade > 60) {
                faixa4++;
            }
            else {
                System.out.println("Idade inválida!");
                i--;
            }

            i++;
        } while (idade != -1);

        System.out.println("\nResultados:");
        System.out.println("" + faixa1 + " pessoa(s) estão entre 0 e 12 anos.");
        System.out.println("" + faixa2 + " pessoa(s) estão entre 13 e 21 anos.");
        System.out.println("" + faixa3 + " pessoa(s) estão entre 22 e 60 anos.");
        System.out.println("" + faixa4 + " pessoa(s) estão acima de 60 anos.");
    }
}
