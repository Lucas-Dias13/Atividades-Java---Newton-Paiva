public class Gerente extends Funcionario {

    public static final double SALARIO_MINIMO = 1412.00;

    public Gerente(String nome, String cpf) {
        super(nome, cpf);
    }

    public double calcularSalario() {
        return 3 * SALARIO_MINIMO;
    }
}
