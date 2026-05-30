import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int num[] = new int[15];
        int numInverso[] = new int[15];

        for(int i = 0; i < num.length; i++) {
            System.out.println("Digite o " + (i + 1) + "º número inteiro");
            num[i] = ler.nextInt();
        }
        for(int i = 0; i < numInverso.length; i++) {
            numInverso[i] = num[num.length - 1 - i];
        }
    }
}
