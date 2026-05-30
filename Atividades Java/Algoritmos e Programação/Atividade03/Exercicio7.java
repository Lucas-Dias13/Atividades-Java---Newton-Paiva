import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {

        int num;
        boolean primo;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite um número");
        num = ler.nextInt();

        if (num <= 1)
        {
            System.out.print("O número digitado não é um número primo.");
        }
        else
        {
            primo = true;
            for (int i = 2; i <= Math.sqrt(num); i++)
            {
                if (num % i == 0)
                {
                    primo = false;
                }
            }
            if (primo)
            {
                System.out.println("O número digitado é um número primo.");
            }
            else
            {
                System.out.println("O número digitado não é um número primo.");
            }
        }

    }
}
