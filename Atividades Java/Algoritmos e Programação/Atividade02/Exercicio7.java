public class Exercicio7 {
    public static void main(String[] args) {

        int metros, litros, lata;
        double custo;

        metros = 6 * 10;
        litros = metros / 3;
        lata = litros / 5;
        custo = 50 * lata;

        System.out.println("Serão necessárias " + lata + " latas de tintas, totalizando um custo de " + custo + " reais");

    }
}
