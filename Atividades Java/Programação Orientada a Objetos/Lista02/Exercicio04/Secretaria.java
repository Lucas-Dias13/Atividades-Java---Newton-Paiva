public class Secretaria extends Funcionario {

    public Secretaria(String nome, String cpf) {
        super(nome, cpf);
    }

    public double calcularSalario() {
        return 2000;
    }
}
