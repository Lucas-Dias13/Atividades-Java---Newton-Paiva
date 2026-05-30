import java.util.Random;
import java.util.Scanner;

public class Exercicio06 {
    public static void campoMinado(int[][] campo, boolean[][] revelado) {

        System.out.println();
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (revelado == null || revelado[i][j]) {
                    if (campo[i][j] == -1) {
                        System.out.print(" * ");
                    } else {
                        System.out.print(" " + campo[i][j] + " ");
                    }
                } else {
                    System.out.print(" - ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        int[][] jogo = new int[5][5];
        boolean[][] escolha = new boolean[5][5];
        String modo;
        boolean dificuldade = false;
        boolean perdeu = false;
        int jogadasRestantes = 0;
        int bombas = 0;

        Scanner ler = new Scanner(System.in);
        Random random = new Random();
        System.out.println("\nDeseja jogar em qual dificuldade? (fácil, médio ou difícil)" +
                "\nFácil: 5 bombas. \nMédio: 10 bombas. \nDifícil: 15 bombas.\n");
        modo = ler.next().toLowerCase();
        if (modo.equals("facil") || modo.equals("fácil")) {
            dificuldade = true;
            bombas = 5;
            jogadasRestantes = 25 - bombas;
        } else if (modo.equals("medio") || modo.equals("médio")) {
            dificuldade = true;
            bombas = 10;
            jogadasRestantes = 25 - bombas;
        } else if (modo.equals("dificil") || modo.equals("difícil")) {
            dificuldade = true;
            bombas = 15;
            jogadasRestantes = 25 - bombas;
        }
        if (!dificuldade) {
            System.out.println("\nDificuldade inválida!");
        }
        while (bombas > 0) {
            int linha = random.nextInt(5);
            int coluna = random.nextInt(5);
            if (jogo[linha][coluna] != -1) {
                jogo[linha][coluna] = -1;
                bombas--;
            }
        }
        while (!perdeu && jogadasRestantes > 0) {
            campoMinado(jogo, escolha);
            System.out.println("\nDigite linha e coluna (1-5) para verificar se há uma bomba. Ex: 2 4");
            int linha = ler.nextInt() - 1;
            int coluna = ler.nextInt() - 1;
            if (linha < 0 || linha >= 5 || coluna < 0 || coluna >= 5) {
                System.out.println("\nPosição inválida! Digite novamente.");
                continue;
            }
            if (escolha[linha][coluna]) {
                System.out.println("\nPosição já escolhida anteriormente, digite outra.");
                continue;
            }
            escolha[linha][coluna] = true;
            if (jogo[linha][coluna] == -1) {
                perdeu = true;
                System.out.println("\nVocê encontrou uma bomba e perdeu! Mais sorte da próxima.");
                campoMinado(jogo, null);
            } else {
                jogadasRestantes--;
                if (jogadasRestantes == 0) {
                    System.out.println("\nParabéns, você venceu o campo minado!");
                    campoMinado(jogo, null);
                }
            }
        }
    }
}
