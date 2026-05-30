import java.util.Scanner;

public class Exercicio14 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int matriz[][] = new int[3][3];
        boolean simetrica = true;

        System.out.println("Digite os números inteiros que irão compor a matriz, um por vez:");
        for(int i = 0; i < matriz.length; i++) {
            for(int j = 0; j < matriz.length; j++) {
                matriz[i][j] = ler.nextInt();
            }
        }
        for(int i = 0; i < matriz.length; i++) {
            for(int j = 0; j < matriz.length; j++) {
                if(matriz[i][j] != matriz[j][i]) {
                    simetrica = false;
                    break;
                }
            }
            if(!simetrica) {
                break;
            }
        }
        if(simetrica) {
            System.out.println("A matriz é simétrica.");
        } else {
            System.out.println("A matriz não é simétrica.");
        }
    }
}
