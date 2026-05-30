import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int num[] = new int[10];
        int peso = 0;
        int ponderada = 0;
        int media;

        for(int i = 0; i < num.length; i++) {
            System.out.print("\nDigite o valor do " + (i + 1) + "º número: ");
            num[i] = ler.nextInt();
            ponderada += num[i] * i;
            peso += i;
        }

        media = ponderada / peso;
        System.out.println("\nA média ponderada é: " + media);
    }
}
