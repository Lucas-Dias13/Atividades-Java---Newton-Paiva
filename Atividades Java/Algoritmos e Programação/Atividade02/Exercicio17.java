import java.util.Scanner;

public class Exercicio17 {
    public static void main(String[] args) {

        int numero, centena, dezena, unidade, invertido;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite um número de três dígitos");
        numero = ler.nextInt();
        centena = numero / 100;
        dezena = (numero % 100) / 10;
        unidade = numero % 10;
        invertido = (unidade * 100) + (dezena * 10) + centena;

        System.out.println("O inverso do número de três digitos que foi escrito será: " + invertido);

    }
}
