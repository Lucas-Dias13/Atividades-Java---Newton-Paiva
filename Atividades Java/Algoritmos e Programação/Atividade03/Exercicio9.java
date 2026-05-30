import java.util.Scanner;

public class Exercicio9 {
    public static void main(String[] args) {

        int idade;

        Scanner ler = new Scanner(System.in);
        System.out.println("Qual a idade do nadador?");
        idade = ler.nextInt();

        if (idade >= 5 && idade <= 7)
        {
            System.out.println("Ele fará parte da categoria Infantil");
        }
        else if (idade >= 8 && idade <= 10)
        {
            System.out.println("Ele fará parte da categoria Juvenil");
        }
        else if (idade >= 11 && idade <= 15)
        {
            System.out.println("Ele fará parte da categoria Adolescente");
        }
        else if (idade >= 16 && idade <= 30)
        {
            System.out.println("Ele fará parte da categoria Adulto");
        }
        else if (idade > 30)
        {
            System.out.println("Ele fará parte da categoria Sênior");
        }

    }
}
