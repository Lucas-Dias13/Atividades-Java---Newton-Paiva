import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int num[] = new int[10];

        for(int i = 0; i < num.length; i++) {
            System.out.print("\nDigite o " + (i + 1) + "º número: ");
            num[i] = ler.nextInt();
        }

        System.out.println("\nOs números pares são:");
        for(int i = 0; i < num.length; i++) {
            if(num[i] % 2 == 0) {
                System.out.print(num[i] + "\n");
            }
        }

        System.out.println();
        System.out.println("\nOs números ímpares são:");
        for(int i = 0; i < num.length; i++) {
            if(num[i] % 2 != 0) {
                System.out.print(num[i] + "\n");
            }
        }
        System.out.println();
    }
}