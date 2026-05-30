import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int n1, n2;
        double resultado;

        System.out.println("\nDigite o primeiro número inteiro:");
        n1 = ler.nextInt();
        System.out.println("Digite o segundo número inteiro:");
        n2 = ler.nextInt();
        System.out.println("Resultado da divisão entre os dois números: ");
        try {
            resultado = (double) n1 / n2;
            if(n2 == 0) {
                throw new ArithmeticException("Erro! Divisão por zero não é permitida!");
            }
            System.out.println(resultado);
        } catch(ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}