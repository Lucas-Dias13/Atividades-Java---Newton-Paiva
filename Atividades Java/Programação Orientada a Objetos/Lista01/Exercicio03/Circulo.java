public class Circulo {
    private double raio;
    private double area;
    private double perimetro;

    public Circulo(double raio) {
        this.raio = raio;
    }

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    public double getArea() {
        return area;
    }

    public double getPerimetro() {
        return perimetro;
    }

    public void areaCirculo() {
        this.area = Math.PI * Math.pow(raio, 2);
    }

    public void perimetroCirculo() {
        this.perimetro = 2 * Math.PI * raio;
    }
}
