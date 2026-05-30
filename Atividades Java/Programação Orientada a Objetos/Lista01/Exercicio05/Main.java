import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {

        Pessoa pessoa1 = new Pessoa("Lucas", "31992601531", "lucas@gmail.com");
        Pessoa pessoa2 = new Pessoa("Valquiria", "31965428790", "valquiria@gmail.com");
        JOptionPane.showMessageDialog(null, "Dados da primeira pessoa:");
        pessoa1.exibirResultado();
        JOptionPane.showMessageDialog(null, "Dados da segunda pessoa:");
        pessoa2.exibirResultado();
        JOptionPane.showMessageDialog(null, "Digite novos dados para a primeira pessoa:");
        pessoa1.mudarInformacoes();
        JOptionPane.showMessageDialog(null, "Dados atualizados da primeira pessoa:");
        pessoa1.exibirResultado();
        JOptionPane.showMessageDialog(null, "Digite novos dados para a segunda pessoa:");
        pessoa2.mudarInformacoes();
        JOptionPane.showMessageDialog(null, "Dados atualizados da segunda pessoa:");
        pessoa2.exibirResultado();
    }
}