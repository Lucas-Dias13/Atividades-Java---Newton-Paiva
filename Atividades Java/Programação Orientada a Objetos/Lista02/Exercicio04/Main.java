import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(new Secretaria("Valquiria", "137.984.654-23"));
        funcionarios.add(new Gerente("Lucas", "278.526.357-13"));

        double folhaTotal = 0.0;

        for(Funcionario f : funcionarios) {
            double salario = f.calcularSalario();
            folhaTotal += salario;
            System.out.println("\nFuncionário: " + f.getNome() + "\nSalário: " + salario);
        }

        System.out.println("\nFolha total da empresa: R$" + folhaTotal);
    }
}