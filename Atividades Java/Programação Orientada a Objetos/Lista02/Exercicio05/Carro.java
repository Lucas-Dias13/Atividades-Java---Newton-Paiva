public class Carro {
    private Motor motor;

    public Carro(int potencia) {
        this.motor = new Motor(potencia);
    }

    public void ligarCarro() {
        motor.ligar();
        System.out.println("Carro ligado!");
    }
}
