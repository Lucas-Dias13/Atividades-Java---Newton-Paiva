import java.util.Scanner;
import java.util.InputMismatchException;

public class Exercicio06 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int tamanho, indice1, indice2;
        double resultado;

        try {
            System.out.println("\nDigite qual será o tamanho do vetor. Contendo no minimo dois números.");
            tamanho = ler.nextInt();
            if(tamanho >= 2) {
                int vetor[] = new int[tamanho];
                for(int i = 0; i < vetor.length; i++) {
                    System.out.println("Digite o " + (i + 1) + "º número inteiro:");
                    vetor[i] = ler.nextInt();
                }
                System.out.println("Escolha duas posições dentro do vetor para realizar uma divisão entre os números. Entre 1 e " + tamanho);
                System.out.println("Primeira posição:");
                indice1 = ler.nextInt();
                System.out.println("Segunda posição:");
                indice2 = ler.nextInt();
                System.out.println("\nPrimeiro valor: " + indice1 + "º posição vale " + vetor[indice1 - 1] +
                                "\nSegundo valor: " + indice2 + "º posição vale " + vetor[indice2 - 1]);
                System.out.print("E o valor da divisão entre eles é: ");
                resultado = (double) vetor[indice1 - 1] / vetor[indice2 - 1];
                if(vetor[indice2 - 1] == 0) {
                    throw new ArithmeticException("Erro! Não é possivel efetuar divisões por zero!");
                }
                System.out.print(resultado);
            } else {
                System.out.println("Erro! O vetor deve ter, no minimo, o tamanho de dois números!");
            }
        } catch(NegativeArraySizeException e) {
            System.out.println("Erro! O tamanho do vetor não pode ser negativo!");
        } catch(InputMismatchException e) {
            System.out.println("Erro! O número digitado tem que ser do tipo inteiro!");
        } catch(ArrayIndexOutOfBoundsException e) {
            System.out.println("Erro! As duas posições devem ser validas dentro do vetor!");
        } catch(ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}
