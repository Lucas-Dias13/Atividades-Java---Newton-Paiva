import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {

        Circulo circulo = new Circulo(5);
        circulo.areaCirculo();
        circulo.perimetroCirculo();

        Retangulo retangulo = new Retangulo(10, 6);
        retangulo.areaRetangulo();
        retangulo.perimetroRetangulo();

        String mensagem = String.format("A área do circulo é: %.2f \nO perimetro do circulo é: %.2f " +
                "\nA área do retângulo é: %.2f \nO perimetro do retângulo é: %.2f",
                circulo.getArea(), circulo.getPerimetro(), retangulo.getArea(), retangulo.getPerimetro());

        JOptionPane.showMessageDialog(null, mensagem);
    }
}