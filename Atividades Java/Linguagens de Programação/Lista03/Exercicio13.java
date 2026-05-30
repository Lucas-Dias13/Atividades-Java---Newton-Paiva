import java.util.Scanner;

public class Exercicio13 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int matriz[][] = new int[3][3];
        int linha[] = new int[3];
        int coluna[] = new int[3];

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
                linha[i] += matriz[i][j];
                coluna[j] += matriz[i][j];
            }
        }
        System.out.println("\n\nA soma das linhas e colunas da matriz, separadamente, será:\n");
        for(int i = 0; i < matriz.length; i++) {
            System.out.println("Linha " + (i + 1) + ": " + linha[i]);
            System.out.println("Coluna " + (i + 1) + ": " + coluna[i]);
        }
    }
}
