import java.util.Scanner;

public class Exercicio09 {
    public static void main(String[] args) {

        int i = 0, somaPar = 0;
        Scanner ler = new Scanner(System.in);

        System.out.println("\nDigite um número inteiro. Para finalizar o programa digite 0.");
        int numero = ler.nextInt();

        if (numero == 0) {
            System.out.println("\nPrograma finalizado.");
        }

        while (numero != 0) {
            if (numero % 2 == 0) {
                somaPar += numero;
                i++;
            }

            System.out.println("Digite um número inteiro novamente. Para finalizar o programa digite 0.");
            numero = ler.nextInt();
        }

        if (somaPar == 0) {
            System.out.println("\nNenhum número par foi digitado.");
        }
        else {
            int media = somaPar / i;
            System.out.println("A média aritmética dos números pares digitados será de: " + media);
        }
    }
}
