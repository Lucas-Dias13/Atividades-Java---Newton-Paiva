import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {

        int i = 0, homens = 0, mulheres = 0;
        double maiorAltura = Double.MIN_VALUE, menorAltura = Double.MAX_VALUE, somaAltura = 0;
        Scanner ler = new Scanner(System.in);

        while (i < 50) {
            System.out.println("\nPessoa " + (i + 1));
            System.out.println("Digite a altura em metros: ");
            double altura = ler.nextDouble();
            System.out.println("Digite o sexo da pessoa, sendo M para masculino e F para feminino: ");
            String sexo = ler.next().toUpperCase();

            if (!sexo.equals("M") && !sexo.equals("F")) {
                System.out.println("Sexo inválido, utilize apenas M ou F.");
                continue;
            }

            if (altura > maiorAltura) {
                maiorAltura = altura;
            }

            if (altura < menorAltura) {
                menorAltura = altura;
            }

            if (sexo.equals("F")) {
                somaAltura += altura;
                mulheres++;
            }
            else {
                homens++;
            }

            i++;
        }

        double media = somaAltura / mulheres;
        double percentualHomem = (double) homens / (homens + mulheres) * 100;

        System.out.printf("\nA maior altura do grupo é: %.2f\n", maiorAltura);
        System.out.printf("A menor altura do grupo é: %.2f\n", menorAltura);
        System.out.printf("A média de altura entre as mulheres é de: %.2f\n", media);
        System.out.printf("A quantidade de homens foi %d e sua diferença percentual em relação as mulheres é de %.2f%%\n", homens, percentualHomem);
    }
}
