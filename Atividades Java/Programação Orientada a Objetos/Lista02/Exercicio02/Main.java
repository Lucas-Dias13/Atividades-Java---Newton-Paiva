public class Main {
    public static void main(String[] args) {

        CalculadoraVarargs calculo = new CalculadoraVarargs();
        System.out.println("Soma: " + calculo.soma(1, 2, 3, 4, 5));
        System.out.println("Multiplicação: " + calculo.multiplicacao(1, 2, 3, 4, 5));
        System.out.println("Subtração: " + calculo.subtracao(1, 2, 3, 4, 5));
        System.out.println("Divisão: " + calculo.divisao(1, 2, 3, 4, 5));
    }
}