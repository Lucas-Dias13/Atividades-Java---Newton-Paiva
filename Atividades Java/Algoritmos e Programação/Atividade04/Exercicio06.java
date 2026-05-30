import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {

        int candidato1 = 0, candidato2 = 0, candidato3 = 0, candidato4 = 0, nulo = 0, branco = 0, voto, totalVoto = 0;
        Scanner ler = new Scanner(System.in);

        System.out.println("\nDigite o seu voto. \nPara candidatos escolha o número referente, de 1 ao 4. Para votar nulo, digite 5 e para votar em branco, digite 6.");
        voto = ler.nextInt();

        while (voto != 0) {
            switch (voto) {
                case 1:
                    System.out.println("Voto registrado! Digite o próximo.");
                    candidato1++;
                    totalVoto++;
                    break;
                case 2:
                    System.out.println("Voto registrado! Digite o próximo.");
                    candidato2++;
                    totalVoto++;
                    break;
                case 3:
                    System.out.println("Voto registrado! Digite o próximo.");
                    candidato3++;
                    totalVoto++;
                    break;
                case 4:
                    System.out.println("Voto registrado! Digite o próximo.");
                    candidato4++;
                    totalVoto++;
                    break;
                case 5:
                    System.out.println("Voto registrado! Digite o próximo.");
                    nulo++;
                    totalVoto++;
                    break;
                case 6:
                    System.out.println("Voto registrado! Digite o próximo.");
                    branco++;
                    totalVoto++;
                    break;
                default:
                    System.out.println("Voto inválido! Digite o próximo.");
                    break;
            }

            voto = ler.nextInt();
        }

        if (totalVoto == 0) {
            System.out.println("\nNenhum voto foi registrado.");
        }
        else {
            double percentualCandidato1 = (double) candidato1 / totalVoto * 100;
            double percentualCandidato2 = (double) candidato2 / totalVoto * 100;
            double percentualCandidato3 = (double) candidato3 / totalVoto * 100;
            double percentualCandidato4 = (double) candidato4 / totalVoto * 100;
            double percentualNulo = (double) nulo / totalVoto * 100;
            double percentualBranco = (double) branco / totalVoto * 100;

            System.out.println("\nResultado das eleições:");
            System.out.printf("Candidato 1: %d voto(s), referente a %.2f%% dos votos totais.\n", candidato1, percentualCandidato1);
            System.out.printf("Candidato 2: %d voto(s), referente a %.2f%% dos votos totais.\n", candidato2, percentualCandidato2);
            System.out.printf("Candidato 3: %d voto(s), referente a %.2f%% dos votos totais.\n", candidato3, percentualCandidato3);
            System.out.printf("Candidato 4: %d voto(s), referente a %.2f%% dos votos totais.\n", candidato4, percentualCandidato4);
            System.out.printf("Nulo: %d voto(s), referente a %.2f%% dos votos totais.\n", nulo, percentualNulo);
            System.out.printf("Branco: %d voto(s), referente a %.2f%% dos votos totais.\n", branco, percentualBranco);
        }
    }
}
