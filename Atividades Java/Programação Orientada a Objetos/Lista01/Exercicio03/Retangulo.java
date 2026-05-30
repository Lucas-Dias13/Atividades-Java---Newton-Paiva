public class Retangulo {
    private double base;
    private double altura;
    private double area;
    private double perimetro;

    public Retangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getArea() {
        return area;
    }

    public double getPerimetro() {
        return perimetro;
    }

    public void areaRetangulo() {
        this.area = base * altura;
    }

    public void perimetroRetangulo() {
        this.perimetro = (base * 2) + (altura * 2);
    }
}
