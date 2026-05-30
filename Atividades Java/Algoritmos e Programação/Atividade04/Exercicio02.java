import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {

        int alunosAprovados = 0, alunosReprovados = 0;
        double somaMedia = 0, mediaClasse = 0;
        Scanner ler = new Scanner(System.in);

        for (int i = 0; i < 10; i++) {
            System.out.println("\nDigite o nome do aluno:");
            String nome = ler.next();
            System.out.println("\nDigite as três notas que do aluno:");
            double nota1 = ler.nextDouble();
            double nota2 = ler.nextDouble();
            double nota3 = ler.nextDouble();
            double media = (nota1 + nota2 + nota3) / 3;
            somaMedia += media;
            mediaClasse = somaMedia / (i + 1);

            if (media >= 60) {
                alunosAprovados++;
            }
            else {
                alunosReprovados++;
            }
        }

        System.out.printf("\nA média da classe foi: %.1f\n", mediaClasse);
        System.out.println("A quantidade de alunos aprovados foram: " + alunosAprovados);
        System.out.println("A quantidade de alunos reprovados foram: " + alunosReprovados);

    }
}