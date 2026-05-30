import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args) {

        int idade;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite a sua idade");
        idade = ler.nextInt();

        if (idade < 16)
        {
            System.out.println("Você ainda não é um eleitor.");
        }
        else if (idade >= 18 && idade <= 65)
        {
            System.out.println("Você é um eleitor obrigatório.");
        }
        else if (idade >= 16 && idade < 18 || idade > 65)
        {
            System.out.println("Você é um eleitor facultativo.");
        }

    }
}
