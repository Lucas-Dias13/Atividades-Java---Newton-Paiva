import java.util.Scanner;

public class Exercicio05 {
    public static double calcularRaiz(double numero) {
        if(numero < 0) {
            throw new IllegalArgumentException("Erro! O número não pode ser negativo!");
        }
        return Math.sqrt(numero);
    }

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double num;

        System.out.println("\nDigite o número que deseja obter o valor da raiz quadrada:");
        num = ler.nextDouble();
        try {
            System.out.println("A raiz quadrada de " + num + " é: " + calcularRaiz(num));
        } catch(IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
