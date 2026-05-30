import javax.swing.JOptionPane;

public class ContaBancaria {
    private int numeroConta;
    private String titular;
    private double saldo;

    public ContaBancaria(int numero, String titular, double saldo) {
        this.numeroConta = numero;
        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositarDinheiro(double deposito) {
        this.saldo += deposito;
    }

    public void sacarDinheiro(double saque) {
        if(saque <= saldo) {
            this.saldo -= saque;
        } else {
            JOptionPane.showMessageDialog(null, "Saldo insuficiente!");
        }
    }

    public void exibirSaldo() {
        JOptionPane.showMessageDialog(null, "Conta: " + numeroConta +
                "\nNome: " + formatarNome() + "\nSaldo: " + saldo);
    }

    public String formatarNome() {
        String[] palavras = titular.trim().split("\\s+");
        StringBuilder nomeFormatado = new StringBuilder();
        String[] preposicoes = {"de", "da", "das", "do", "dos", "e"};
        if(palavras.length == 0) {
            return "";
        }
        nomeFormatado.append(palavras[0].toUpperCase()).append(" ");
        for(int i = 1; i < palavras.length - 1; i++) {
            String palavra = palavras[i].toLowerCase();
            boolean umaPreposicao = false;
            for(String prep : preposicoes) {
                if(palavra.equals(prep)) {
                    umaPreposicao = true;
                    break;
                }
            }
            if(!umaPreposicao) {
                nomeFormatado.append(Character.toUpperCase(palavra.charAt(0))).append(". ");
            }
        }
        String ultimo = palavras[palavras.length - 1];
        nomeFormatado.append(ultimo.toUpperCase());
        return nomeFormatado.toString();
    }
}
