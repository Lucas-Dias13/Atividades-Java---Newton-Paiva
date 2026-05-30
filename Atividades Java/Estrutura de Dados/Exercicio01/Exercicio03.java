import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int numero;
        int pares[] = new int[5];
        int contagemPares = 0;
        int impares[] = new int[5];
        int contagemImpares = 0;

        for(int i = 0; i < 10; i++) {
            System.out.println("Digite o " + (i + 1) + "º número inteiro do vetor:");
            numero = ler.nextInt();
            if(numero % 2 == 0) {
                if(contagemPares < 5) {
                    pares[contagemPares] = numero;
                    contagemPares++;
                } else {
                    System.out.println("Já foram preenchidos as cinco posições pares. Digite números impares.");
                    i--;
                }
            } else if(numero % 2 != 0) {
                if(contagemImpares < 5) {
                    impares[contagemImpares] = numero;
                    contagemImpares++;
                } else {
                    System.out.println("Já foram preenchidos as cinco posições impares. Digite números pares.");
                    i--;
                }
            }
        }
        System.out.println("Lista dos números pares:");
        for(int i = 0; i < pares.length; i++) {
            System.out.print(pares[i] + " ");
        }
        System.out.println("\nLista dos números impares:");
        for(int i = 0; i < impares.length; i++) {
            System.out.print(impares[i] + " ");
        }
    }
}
