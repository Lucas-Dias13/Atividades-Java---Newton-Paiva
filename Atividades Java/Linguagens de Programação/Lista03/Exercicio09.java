import java.util.Scanner;

public class Exercicio09 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int matriz[][] = new int[4][4];
        int maior = Integer.MIN_VALUE;
        int posicao1 = 0;
        int posicao2 = 0;

        System.out.println("Digite os números inteiros que irão compor a matriz, um por vez:");
        for(int i = 0; i < matriz.length; i++) {
            for(int j = 0; j < matriz.length; j++) {
                matriz[i][j] = ler.nextInt();
                if(matriz[i][j] > maior) {
                    maior = matriz[i][j];
                    posicao1 = i;
                    posicao2 = j;
                }
            }
        }
        System.out.println("Exibição da matriz:");
        for(int i = 0; i < matriz.length; i++) {
            System.out.println();
            for(int j = 0; j < matriz.length; j++) {
                System.out.print(" " + matriz[i][j]);
            }
        }
        System.out.println();
        System.out.println("\nO maior valor armazenado na matriz será " + maior + " na posição [" + posicao1 + "][" + posicao2 + "]");
    }
}
