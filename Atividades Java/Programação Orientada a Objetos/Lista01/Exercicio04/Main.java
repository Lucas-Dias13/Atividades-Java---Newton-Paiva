import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {

        int numero = Integer.parseInt(JOptionPane.showInputDialog("Informe o número da conta do titular"));
        String nome = JOptionPane.showInputDialog("Informe o nome do titular");
        double saldo = Double.parseDouble(JOptionPane.showInputDialog("Informe o saldo da conta"));
        ContaBancaria conta = new ContaBancaria(numero, nome, saldo);
        conta.exibirSaldo();
        double valorDeposito = Double.parseDouble(JOptionPane.showInputDialog("Informe o valor do deposito"));
        conta.depositarDinheiro(valorDeposito);
        conta.exibirSaldo();
        double valorSaque = Double.parseDouble(JOptionPane.showInputDialog("Informe o valor do saque"));
        conta.sacarDinheiro(valorSaque);
        conta.exibirSaldo();
    }
}