import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {

        char[][][] salas = new char[3][5][10];
        int escolherSala;

        Scanner ler = new Scanner(System.in);
        for (int sala = 0; sala < 3; sala++) {
            for (int fileira = 0; fileira < 5; fileira++) {
                for (int assento = 0; assento < 10; assento++) {
                    salas[sala][fileira][assento] = 'L';
                }
            }
        }
        salas[2][3][8] = 'O';
        salas[1][0][4] = 'O';
        salas[2][4][5] = 'O';
        salas[2][1][6] = 'O';
        salas[0][2][5] = 'O';
        System.out.println("\nEscolha a sala que deseja verificar os asssentos (1, 2 ou 3):");
        escolherSala = ler.nextInt();
        if (escolherSala < 1 || escolherSala > 3) {
            System.out.println("\nOpção inválida! Escolha a sala 1, 2 ou 3.");
        }
        else {
            //escolherSala = escolherSala - 1;
            System.out.println("\nMapa da sala " + escolherSala + ":");
            for (int fileira = 0; fileira < 5; fileira++) {
                System.out.print("Fileira " + (fileira + 1) + ": ");
                for (int assento = 0; assento < 10; assento++) {
                    System.out.print(" " + salas[escolherSala - 1][fileira][assento]);
                }
                System.out.println();
            }
        }
    }
}
