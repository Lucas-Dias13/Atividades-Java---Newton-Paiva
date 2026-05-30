import java.util.Scanner;

public class Exercicio9 {
    public static void main(String[] args) {

        boolean oper1, oper2, resultado;
        Scanner ler = new Scanner(System.in);
        System.out.println("Digite o primeiro valor booleano (true ou false)");
        oper1 = ler.nextBoolean();
        System.out.println("Digite o segundo valor booleano (true ou false)");
        oper2 = ler.nextBoolean();

        resultado = oper1 && oper2;

        System.out.println("A operação lógica AND entre os valores booleanos digitados será: " + resultado);

    }
}
