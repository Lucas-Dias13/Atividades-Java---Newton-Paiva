import java.util.Scanner;

public class Exercicio13 {
    public static void main(String[] args) {

        double total = 0, totalCompra = 0;
        String descricao;
        Scanner ler = new Scanner(System.in);

        do {
            System.out.println("\nDigite a descrição do produto. Se desejar finalizar o programa digite 'FIM'");
            descricao = ler.next().toUpperCase();
            if (!descricao.equals("FIM")) {
                System.out.println("Qual o preço do produto?");
                double preco = ler.nextDouble();
                System.out.println("Qual a quantidade do produto?");
                int quantidade = ler.nextInt();
                total = preco * quantidade;
                totalCompra += total;
            }
        } while (!descricao.equals("FIM"));

        System.out.printf("\nO valor total da compra será: %.2fR$\n", totalCompra);
    }
}