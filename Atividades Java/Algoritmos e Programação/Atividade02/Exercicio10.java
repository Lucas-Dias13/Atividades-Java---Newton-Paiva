import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {

        int idade;
        double altura;

        Scanner ler = new Scanner(System.in);
        System.out.println("Qual a sua idade?");
        idade = ler.nextInt();
        System.out.println("Qual a sua altura?");
        altura = ler.nextDouble();

        System.out.println("Você está com " + idade + " anos e possui " + altura + " metros de altura");
        
    }
}
