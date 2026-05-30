import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {

        int[][] matriz = new int[2][3];
        int[][] matrizTransposta = new int[3][2];

        Scanner ler = new Scanner(System.in);
        System.out.println();
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]: ");
                matriz[i][j] = ler.nextInt();
            }
        }
        for (int i = 0; i < matrizTransposta.length; i++) {
            for (int j = 0; j < matrizTransposta[i].length; j++) {
                matrizTransposta[i][j] = matriz[j][i];
            }
        }
        System.out.println("\nMatriz original:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(" " + matriz[i][j]);
            }
            System.out.println();
        }
        System.out.println("\nMatriz transposta:");
        for (int i = 0; i < matrizTransposta.length; i++) {
            for (int j = 0; j < matrizTransposta[i].length; j++) {
                System.out.print(" " + matrizTransposta[i][j]);
            }
            System.out.println();
        }
    }
}
