import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int matriz1[][] = new int[3][3];
        int matriz2[][] = new int[3][3];
        int matriz3[][] = new int[3][3];

        System.out.println("Digite os números que irão compor a primeira matriz, um por vez:");
        for(int i = 0; i < matriz1.length; i++) {
            for(int j = 0; j < matriz1.length; j++) {
                matriz1[i][j] = ler.nextInt();
            }
        }
        System.out.println("Digite os números que irão compor a segunda matriz, um por vez:");
        for(int i = 0; i < matriz2.length; i++) {
            for(int j = 0; j < matriz2.length; j++) {
                matriz2[i][j] = ler.nextInt();
            }
        }
        System.out.println("A soma das matrizes será:");
        for(int i = 0; i < matriz3.length; i++) {
            System.out.println();
            for(int j = 0; j < matriz3.length; j++) {
                matriz3[i][j] = matriz1[i][j] + matriz2[i][j];
                System.out.print(" " + matriz3[i][j]);
            }
        }
    }
}
