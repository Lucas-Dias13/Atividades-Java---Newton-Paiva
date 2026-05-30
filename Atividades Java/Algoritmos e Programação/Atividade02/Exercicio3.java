import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {

        int baseMaior, baseMenor, altura, area;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite o valor da base maior do trapézio");
        baseMaior = ler.nextInt();
        System.out.println("Digite o valor da base menor do trapézio");
        baseMenor = ler.nextInt();
        System.out.println("Digite a altura do trapézio");
        altura = ler.nextInt();
        area = ((baseMaior + baseMenor) * altura) / 2;

        System.out.println("A área do trapézio é: " + area);

    }
}
