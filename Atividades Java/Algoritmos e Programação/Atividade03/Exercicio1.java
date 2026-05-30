import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {

        double nota1, nota2, nota3, media, notaExame;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite a primeira nota");
        nota1 = ler.nextDouble();
        System.out.println("Digite a segunda nota");
        nota2 = ler.nextDouble();
        System.out.println("Digite a terceira nota");
        nota3 = ler.nextDouble();
        media = (nota1 + nota2 + nota3) / 3;
        notaExame = 12 - media;

        if (media < 3)
        {
            System.out.println("Reprovado!");
            System.out.printf("Sua média foi %.2f pontos, se esforce mais na próxima!%n", media);
        }
        else if (media >= 3 && media < 7)
        {
            System.out.printf("Sua média foi %.2f pontos, será necessário realizar o exame!%n", media);
            System.out.printf("Você precisará tirar %.2f pontos!%n", notaExame);
        }
        else
        {
            System.out.println("Aprovado!");
            System.out.printf("Sua média foi %.2f pontos, parabéns!%n", media);
        }

    }
}