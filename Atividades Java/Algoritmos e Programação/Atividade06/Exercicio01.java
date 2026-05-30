import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {

        int[] numeros = new int[5];

        Scanner ler = new Scanner(System.in);
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("\nDigite o " + (i + 1) + "º número inteiro:");
            numeros[i] = ler.nextInt();
        }
        System.out.println("\nAgora, digite um número inteiro para verificar se este número está dentro do vetor.");
        int tentativa = ler.nextInt();
        boolean contem = false;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == tentativa) {
                System.out.println("\nNúmero encontrado no vetor, na posição " + (i));
                contem = true;
                break;
            }
        }
        if (!contem) {
            System.out.println("\nO número digitado não está dentro do vetor.");
        }
    }
}