public class Exercicio01 {
    public static void main(String[] args) {

        int matriz[][] = {{1, 4, 7}, {2, 5, 8}, {3, 6, 9}};

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(" " + matriz[i][j]);
            }
            System.out.println();
        }
    }
}