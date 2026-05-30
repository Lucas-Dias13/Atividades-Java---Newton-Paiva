import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int matriz[][] = new int[3][3];
        int soma;

        System.out.println("Digite os números inteiros que irão compor a matriz, um por vez:");
        for(int i = 0; i < matriz.length; i++) {
            for(int j = 0; j < matriz.length; j++) {
                matriz[i][j] = ler.nextInt();
            }
        }
        System.out.println("\nExibição da matriz:");
        for(int i = 0; i < matriz.length; i++) {
            System.out.println();
            for(int j = 0; j < matriz.length; j++) {
                System.out.print(" " + matriz[i][j]);
            }
        }
        System.out.println();
        soma = matriz[0][0] + matriz[1][1] + matriz[2][2];
        System.out.println("\nA soma dos elementos da diagonal principal é: " + soma);
    }
}
