public class CalculadoraVarargs {

    public double soma(double... valores) {
        double total = 0.0;
        for(double v : valores) {
            total += v;
        }
        return total;
    }

    public double multiplicacao(double... valores) {
        double total = 1.0;
        for(double v : valores) {
            total *= v;
        }
        return total;
    }

    public double subtracao(double valorInicial, double... valores) {
        double resultado = valorInicial;
        for(double v : valores) {
            resultado -= v;
        }
        return resultado;
    }

    public double divisao(double valorInicial, double... elementos) {
        double resultado = valorInicial;
        for(double e : elementos) {
            resultado /= e;
        }
        return resultado;
    }
}
