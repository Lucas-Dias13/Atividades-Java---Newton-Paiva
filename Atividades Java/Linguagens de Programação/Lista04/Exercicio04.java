import java.util.Scanner;

class IdadeInvalidaException extends Exception {
    public IdadeInvalidaException(String mensagem) {
        super(mensagem);
    }
}

public class Exercicio04 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int idade;

        try {
            System.out.println("Digite sua idade:");
            idade = ler.nextInt();

            if(idade < 0 || idade > 150) {
                throw new IdadeInvalidaException("Erro! Idade inválida! \nA idade deve estar entre 0 e 150.");
            }
            System.out.println("Sua idade é: " + idade + " anos.");

        } catch(IdadeInvalidaException e) {
            System.out.println(e.getMessage());
        }
    }
}
