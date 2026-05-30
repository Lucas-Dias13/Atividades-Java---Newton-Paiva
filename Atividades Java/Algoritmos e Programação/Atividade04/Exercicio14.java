import java.util.Scanner;

public class Exercicio14 {
    public static void main(String[] args) {

        double mediaTotal = 0, somaMedia = 0;
        int aprovados = 0, reprovados = 0, i = 0;
        String nome;
        Scanner ler = new Scanner(System.in);

        do {
            System.out.println("\nDigite o nome do aluno. Se desejar finalizar o programa digite 'FIM'");
            nome = ler.next();
            if (!nome.equals("FIM") && !nome.equals("fim")) {
                System.out.println("Informe a primeira nota do aluno.");
                double nota1 = ler.nextDouble();
                System.out.println("Digite a segunda nota do aluno.");
                double nota2 = ler.nextDouble();
                System.out.println("Digite a terceira nota do aluno.");
                double nota3 = ler.nextDouble();
                double media = (nota1 + nota2 + nota3) / 3;
                if (media >= 60) {
                    System.out.println("\nParabéns, " + nome + "! Você foi aprovado(a).");
                    aprovados++;
                }
                else {
                    System.out.println("" + nome + " você foi reprovado(a), estude mais!");
                    reprovados++;
                }
                somaMedia += media;
                i++;
            }
        } while (!nome.equals("FIM") && !nome.equals("fim"));

        mediaTotal = somaMedia / i;
        System.out.println("\nResultados:");
        System.out.printf("A média da classe foi: %.2f\n", mediaTotal);
        System.out.println("" + aprovados + " aluno(s) foram aprovados.");
        System.out.println("" + reprovados + " aluno(s) foram reprovados.");
    }
}
