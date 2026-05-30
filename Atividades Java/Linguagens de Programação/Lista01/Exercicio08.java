import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int l1, l2, c1, c2;

        System.out.print("\nDigite quantas linhas terá a primeira matriz: ");
        l1 = ler.nextInt();
        System.out.print("Digite quantas colunas terá a primeira matriz: ");
        c1 = ler.nextInt();
        System.out.print("\nDigite quantas linhas terá a segunda matriz: ");
        l2 = ler.nextInt();
        System.out.print("Digite quantas colunas terá a segunda matriz: ");
        c2 = ler.nextInt();
        if(l1 == c2 && l2 == c1) {
            int matriz1[][] = new int[l1][c1];
            System.out.println("\nEscreva os " + (l1 * c1) + " números que irão compor a primeira matriz, um de cada vez.");
            for(int i = 0; i < l1; i++) {
                for(int j = 0; j < c1; j++) {
                    matriz1[i][j] = ler.nextInt();
                }
            }
            int matriz2[][] = new int[l2][c2];
            System.out.println("Escreva os " + (l2 * c2) + " números que irão compor a segunda matriz, um de cada vez.");
            for(int i = 0; i < l2; i++) {
                for(int j = 0; j < c2; j++) {
                    matriz2[i][j] = ler.nextInt();
                }
            }
            int matrizVezes[][] = new int[l1][c2];
            for(int i = 0; i < l1; i++) {
                for(int j = 0; j < c2; j++) {
                    for(int k = 0; k < c1; k++) {
                        matrizVezes[i][j] += matriz1[i][k] * matriz2[k][j];
                    }
                }
            }
            System.out.println("\nResultado da multiplicação das matrizes:");
            for(int i = 0; i < l1; i++) {
                System.out.println();
                for(int j = 0; j < c2; j++) {
                    System.out.print(matrizVezes[i][j] + " ");
                }
            }
            System.out.println();
        } else {
            System.out.println("\nNão é possivel multiplicar essas matrizes!");
        }
    }
}
