import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int n;
        int valor = 1;

        System.out.println("\nEscreva quantas linhas e quantas colunas a matriz terá, não podendo ser menor que 2 e nem maior que 5.");
        n = ler.nextInt();
        if(n < 2 || n > 5) {
            System.out.println("O número digitado não atende aos requisitos!");
        } else {
            int matriz[][] = new int[n][n];
            for(int i = 0; i < n; i++) {
                for(int j = 0; j < n; j++) {
                    matriz[i][j] = valor++;
                }
            }
            System.out.println("\nMatriz original:");
            for(int i = 0; i < n; i++) {
                System.out.println();
                for(int j = 0; j < n; j++) {
                    System.out.print(matriz[i][j] + " ");
                }
            }
            System.out.println();
            int quadMatriz[][] = new int[n][n];
            for(int i = 0; i < n; i++) {
                for(int j = 0; j < n; j++) {
                    for(int k = 0; k < n; k++) {
                        quadMatriz[i][j] += matriz[i][k] * matriz[k][j];
                    }
                }
            }
            System.out.println("\nQuadrado da matriz:");
            for(int i = 0; i < n; i++) {
                System.out.println();
                for(int j = 0; j < n; j++) {
                    System.out.print(quadMatriz[i][j] + " ");
                }
            }
            System.out.println();
        }
    }
}
