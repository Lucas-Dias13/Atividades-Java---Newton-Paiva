import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {

        int[] numeros = new int[10];

        Scanner ler = new Scanner(System.in);
        for (int i = 0; i < 10; i++) {
            System.out.println("\nDigite o " + (i + 1) + "º número inteiro:");
            numeros[i] = ler.nextInt();
        }
        int menor = numeros[0], maior = numeros[0];
        int posicaoMenor = 0, posicaoMaior = 0;
        for (int i = 1; i < 10; i++) {
            if (numeros[i] < menor) {
                menor = numeros[i];
                posicaoMenor = i;
            }
            if (numeros[i] > maior) {
                maior = numeros[i];
                posicaoMaior = i;
            }
        }
        System.out.println("\nO maior elemento é o número " + maior + ", localizado na posição " + posicaoMaior);
        System.out.println("O menor elemento é o número " + menor + ", localizado na posição " + posicaoMenor);
    }
}
