import java.util.Scanner;

public class Ods8 {
    public static void main(String[] args) {

        String[] setores = new String[5];
        int[] desempregados = new int[5];
        int[] trabalhadores = new int[5];
        double[] taxas = new double[5];
        int indiceMaior = 0;
        int indiceMenor = 0;

        Scanner ler = new Scanner(System.in);
        for (int i = 0; i < 5; i++) {
            System.out.print("\nDigite o nome do " + (i + 1) + "º setor: ");
            setores[i] = ler.next();
            System.out.print("Digite o número de desempregados no setor " + setores[i] + ": ");
            desempregados[i] = ler.nextInt();
            System.out.print("Digite o número total de trabalhadores no setor " + setores[i] + ": ");
            trabalhadores[i] = ler.nextInt();
            if (trabalhadores[i] == 0) {
                taxas[i] = 0;
                System.out.println("Número total de trabalhadores não pode ser 0.");
            } else {
                taxas[i] = ((double) desempregados[i] / trabalhadores[i]) * 100;
            }
        }
        for (int i = 0; i < 5; i++) {
            if (taxas[i] > taxas[indiceMaior]) {
                indiceMaior = i;
            }
            if (taxas[i] < taxas[indiceMenor]) {
                indiceMenor = i;
            }
        }
        System.out.println("\nTaxas de desemprego por setor:");
        for (int i = 0; i < 5; i++) {
            System.out.printf("%s: %.2f%%\n", setores[i], taxas[i]);
        }
        System.out.printf("\nSetor com maior taxa de desemprego: %s (%.2f%%)", setores[indiceMaior], taxas[indiceMaior]);
        System.out.printf("\nSetor com menor taxa de desemprego: %s (%.2f%%)\n", setores[indiceMenor], taxas[indiceMenor]);
    }
}