import java.util.Scanner;

public class Exercicio {
    public static void main(String[] args) {

        String[] nomes = new String[20];
        int[] codigo = new int[20];
        double[] mediaConsumo = new double[20];
        double[] mediaValor = new double[20];
        int consulta;
        double tarifa;

        Scanner ler = new Scanner(System.in);
        System.out.println("\nDigite quantos reais é o valor da tarifa do kWh:");
        tarifa = ler.nextDouble();
        for (int i = 0; i < 20; i++) {
            System.out.println("\nCliente " + (i + 1) + ":");
            System.out.print("Nome: ");
            nomes[i] = ler.next();
            System.out.print("Código: ");
            codigo[i] = ler.nextInt();
            System.out.print("Média de consumo em kWh: ");
            mediaConsumo[i] = ler.nextDouble();
            mediaValor[i] = mediaConsumo[i] * tarifa;
        }
        do {
            System.out.println("\nDigite o número referente a opção desejada:");
            System.out.println("1 - Consultar por nome");
            System.out.println("2 - Consultar por código");
            System.out.println("3 - Consultar todos os clientes");
            System.out.println("0 - Sair");
            consulta = ler.nextInt();
            switch (consulta) {
                case 1:
                    System.out.print("\nDigite o nome que deseja consultar: ");
                    String nomeConsulta = ler.next();
                    boolean nomeEncontrado = false;
                    for (int i = 0; i < 20; i++) {
                        if (nomes[i].equalsIgnoreCase(nomeConsulta)) {
                            System.out.println("\n--DADOS DO CLIENTE--");
                            System.out.println("Nome: " + nomes[i]);
                            System.out.println("Código: " + codigo[i]);
                            System.out.printf("Média de consumo: %.2f kWh", mediaConsumo[i]);
                            System.out.printf("\nValor médio: R$ %.2f\n", mediaValor[i]);
                            nomeEncontrado = true;
                        }
                    }
                    if (!nomeEncontrado) {
                        System.out.println("\nCliente não encontrado!");
                    }
                    break;
                case 2:
                    System.out.print("\nDigite o código que deseja consultar: ");
                    int codigoConsulta = ler.nextInt();
                    boolean codigoEncontrado = false;
                    for (int i = 0; i < 20; i++) {
                        if (codigo[i] == codigoConsulta) {
                            System.out.println("\n--DADOS DO CLIENTE--");
                            System.out.println("Nome: " + nomes[i]);
                            System.out.println("Código: " + codigo[i]);
                            System.out.printf("Média de consumo: %.2f kWh", mediaConsumo[i]);
                            System.out.printf("\nValor médio: R$ %.2f\n", mediaValor[i]);
                            codigoEncontrado = true;
                        }
                    }
                    if (!codigoEncontrado) {
                        System.out.println("\nCódigo não encontrado");
                    }
                    break;
                case 3:
                    System.out.println("\nSegue abaixo a tabela contendo todos os clientes:");
                    for (int i = 0; i < 20; i++) {
                        System.out.printf("\nNome: %s \nCódigo: %d \nMédia de consumo: %.2f kWh \nValor médio: R$ %.2f\n", nomes[i], codigo[i], mediaConsumo[i], mediaValor[i]);
                    }
                    break;
                case 0:
                    System.out.println("\nPrograma encerrado.");
                    break;
                default:
                    System.out.println("\nOpção inválida.");
            }
        } while (consulta != 0);
    }
}