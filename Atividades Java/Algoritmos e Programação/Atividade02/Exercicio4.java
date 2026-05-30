import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {

        int celsius;
        double farenheit;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite quantos graus celsius está fazendo");
        celsius = ler.nextInt();
        farenheit = (celsius * 9 / 5) + 32;

        System.out.println("A temperatura  informada em graus farenheit será de: " + farenheit);

    }
}
