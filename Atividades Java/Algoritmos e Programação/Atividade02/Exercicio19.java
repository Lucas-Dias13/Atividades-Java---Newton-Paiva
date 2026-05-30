import java.util.Scanner;

public class Exercicio19 {
    public static void main(String[] args) {

        double altura, base, area;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite a altura do triângulo");
        altura = ler.nextDouble();
        System.out.println("Digite a base do triângulo");
        base = ler.nextDouble();
        area = (base * altura) / 2;

        System.out.println("A área deste triângulo será de: " + area);

    }
}
