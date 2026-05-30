import java.util.Random;

public class Exercicio12 {
    public static void main(String[] args) {
        int matriz[][] = new int[4][4];
        int contador = 0;
        Random random = new Random();

        System.out.println("\nMatriz:");
        for(int i = 0; i < matriz.length; i++) {
            System.out.println();
            for(int j = 0; j < matriz.length; j++) {
                matriz[i][j] = random.nextInt(50);
                System.out.print(" " + matriz[i][j]);
                if(matriz[i][j] > 10) {
                    contador++;
                }
            }
        }
        System.out.println("\n\nA matriz possui " + contador + " números maiores que 10.");
    }
}
