import java.util.Scanner;

public class Exercicio07 {
    public static double calculo(double[] vetor) {
        if(vetor.length == 0) {
            return 0;
        }
        double soma = 0;
        for(int i = 0; i < vetor.length; i++) {
            soma += vetor[i];
        }
        return (double) soma / vetor.length;
    }

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int indice;

        System.out.println("Escolha quantos números terá dentro do vetor.");
        indice = ler.nextInt();
        double num[] = new double[indice];
        for(int i = 0; i < num.length; i++) {
            System.out.println("Digite o " + (i + 1) + "º número do vetor");
            num[i] = ler.nextDouble();
        }
        System.out.println("A média dos números do vetor é de: " + calculo(num));
    }
}
