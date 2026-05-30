import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {

        int[] numeros = {73, 18, 41, 6, 89, 55, 27, 94, 32, 12, 68, 7, 81, 23, 60};
        int verificaNumero;
        boolean encontrado = false;

        Scanner ler = new Scanner(System.in);
        System.out.println("\nDigite um número para verificar se o vetor possui ou não.");
        verificaNumero = ler.nextInt();
        for (int i = 0; i < numeros.length; i++) {
            if (verificaNumero == numeros[i]) {
                System.out.println("\nO vetor possui o número digitado, foi encontrado na posição " + i);
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            System.out.println("\nO vetor não possui o número digitado.");
        }
    }
}
