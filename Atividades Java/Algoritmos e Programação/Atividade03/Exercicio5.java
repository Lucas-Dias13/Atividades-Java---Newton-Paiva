import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {

        int senha, acesso;

        acesso = 4531;
        Scanner ler = new Scanner(System.in);
        System.out.println("Digite a senha");
        senha = ler.nextInt();
        if (senha == acesso)
        {
            System.out.println("Acesso concedido!");
        }
        else
        {
            System.out.println("Acesso negado!");
        }

    }
}
