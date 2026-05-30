import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int num;
        long a = 0, b = 1, fibonacci = 0;

        System.out.printf("\nDigite o valor que irá representar o número de fibonacci: ");
        num = ler.nextInt();
        if(num < 0) {
            System.out.println("O valor digitado deve ser um número inteiro positivo.");
        } else if(num == 0) {
            fibonacci = 0;
        } else {
            for(int i = 0; i < num; i++) {
                fibonacci = a + b;
                a = b;
                b = fibonacci;
            }
        }

        System.out.println("\nO número de fibonacci do valor " + num + " será o: " + fibonacci);
    }
}

// 0 1 1 2 3 5 8 13 21 34 55 89 144