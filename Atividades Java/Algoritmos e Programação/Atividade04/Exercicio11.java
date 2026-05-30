import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {

        int i = 0, tinto = 0, branco = 0, rose = 0;
        char vinho;
        Scanner ler = new Scanner(System.in);

        do {
            System.out.println("\nDigite o tipo de vinho. ('T' pra tinto, 'B' para branco e 'R' para rosê)");
            System.out.println("Digite 'F' para finalizar o programa.");
            vinho = ler.next().toUpperCase().charAt(0);

            if (vinho != 'T' && vinho != 'B' && vinho != 'R' && vinho != 'F') {
                System.out.println("Tipo inválido!");
            }
            else if (vinho == 'T') {
                tinto++;
                i++;
            }
            else if (vinho == 'B') {
                branco++;
                i++;
            }
            else if (vinho == 'R') {
                rose++;
                i++;
            }
        } while (vinho != 'F');

        double percentualTinto = (double) tinto / i * 100;
        double percentualBranco = (double) branco / i * 100;
        double percentualRose = (double) rose / i * 100;

        System.out.printf("\nA quantidade de vinhos tintos é %.2f%% do total de vinhos no estoque.\n", percentualTinto);
        System.out.printf("A quantidade de vinhos brancos é %.2f%% do total de vinhos no estoque.\n", percentualBranco);
        System.out.printf("A quantidade de vinhos rosê é %.2f%% do total de vinhos no estoque.", percentualRose);
    }
}
