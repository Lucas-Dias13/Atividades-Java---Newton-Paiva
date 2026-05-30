import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {

        int par = 0, impar = 0, somaPar = 0, somaImpar = 0;
        Scanner ler = new Scanner(System.in);

        for (int i = 0; i < 10; i++) {
            System.out.println("\nDigite o " + (i + 1) + "º número inteiro, não podendo ser zero");
            int numero = ler.nextInt();

            if (numero == 0) {
                System.out.println("O número zero não pode ser considerado!");
                i--;
            }
            else {
                if (numero % 2 == 0) {
                    par++;
                    somaPar += numero;
                }
                else {
                    impar++;
                    somaImpar += numero;
                }
            }
        }

        System.out.println("\nQuantidade de números pares: " + par);
        System.out.println("Quantidade de números impares: " + impar);
        System.out.println("Soma de todos os valores pares: " + somaPar);
        System.out.println("Soma de todos os valores impares: " + somaImpar);

    }
}