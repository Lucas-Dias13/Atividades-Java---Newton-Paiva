import java.util.Scanner;

public class Exercicio05 {
    public static void tabuleiro(char[][] tabela) {

        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(tabela[i][j] + " | ");
            }
        System.out.println("\n-------------");
        }
    }

    public static boolean verificarVencedor(char[][] tabela, char jogador) {

        for (int i = 0; i < 3; i++) {
            if ((tabela[i][0] == jogador && tabela[i][1] == jogador && tabela[i][2] == jogador) ||
                    (tabela[0][i] == jogador && tabela[1][i] == jogador && tabela[2][i] == jogador)) {
                return true;
            }
        }
        if ((tabela[0][0] == jogador && tabela[1][1] == jogador && tabela[2][2] == jogador) ||
                (tabela[0][2] == jogador && tabela[1][1] == jogador && tabela[2][0] == jogador)) {
            return true;
        }
        return false;
    }

    public static void main(String[] args) {

        char[][] jogo = new char[3][3];
        char jogadorAtual = 'X';
        boolean vencedor = false;
        int jogadas = 0;

        Scanner ler = new Scanner(System.in);
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                jogo[i][j] = ' ';
            }
        }
        while (!vencedor && jogadas < 9) {
            tabuleiro(jogo);
            System.out.printf("Jogador %c, escolha linha (1-3) e coluna (1-3) (ex: 1 1, 2 3, 3 1...): ", jogadorAtual);
            int linha = ler.nextInt() - 1;
            int coluna = ler.nextInt() - 1;
            if (linha >= 0 && linha < 3 && coluna >= 0 && coluna < 3 && jogo[linha][coluna] == ' ') {
                jogo[linha][coluna] = jogadorAtual;
                jogadas++;
                if (verificarVencedor(jogo, jogadorAtual)) {
                    tabuleiro(jogo);
                    System.out.println("Jogador " + jogadorAtual + " venceu!");
                    vencedor = true;
                }
                else {
                    jogadorAtual = (jogadorAtual == 'X') ? 'O' : 'X';
                }
            }
            else {
                System.out.println("\nJogada inválida, tente novamente!");
            }
        }
        if (!vencedor) {
            tabuleiro(jogo);
            System.out.println("Terminou empatado, deu velha!");
        }
    }
}
