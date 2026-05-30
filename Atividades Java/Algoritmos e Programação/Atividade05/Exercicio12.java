import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args) {

        String[] nomes = new String[10];
        int[] idade = new int[10];
        double[] altura = new double[10];

        Scanner ler = new Scanner(System.in);
        for (int i = 0; i < nomes.length; i++) {
            System.out.println("\nDigite o " + (i + 1) + "º nome.");
            nomes[i] = ler.next();
        }
        for (int i = 0; i < idade.length; i++) {
            System.out.println("\nDigite a idade da " + (i + 1) + "ª pessoa.");
            idade[i] = ler.nextInt();
        }
        for (int i = 0; i < altura.length; i++) {
            System.out.println("\nDigite a altura da " + (i + 1) + "ª pessoa.");
            altura[i] = ler.nextDouble();
        }
        System.out.println("\nInformações da 1ª pessoa: \nNome: " + nomes[0] + "\nIdade: " + idade[0] + "\nAltura " + altura[0]);
        System.out.println("\nInformações da 2ª pessoa: \nNome: " + nomes[1] + "\nIdade: " + idade[1] + "\nAltura " + altura[1]);
        System.out.println("\nInformações da 3ª pessoa: \nNome: " + nomes[2] + "\nIdade: " + idade[2] + "\nAltura " + altura[2]);
        System.out.println("\nInformações da 4ª pessoa: \nNome: " + nomes[3] + "\nIdade: " + idade[3] + "\nAltura " + altura[3]);
        System.out.println("\nInformações da 5ª pessoa: \nNome: " + nomes[4] + "\nIdade: " + idade[4] + "\nAltura " + altura[4]);
        System.out.println("\nInformações da 6ª pessoa: \nNome: " + nomes[5] + "\nIdade: " + idade[5] + "\nAltura " + altura[5]);
        System.out.println("\nInformações da 7ª pessoa: \nNome: " + nomes[6] + "\nIdade: " + idade[6] + "\nAltura " + altura[6]);
        System.out.println("\nInformações da 8ª pessoa: \nNome: " + nomes[7] + "\nIdade: " + idade[7] + "\nAltura " + altura[7]);
        System.out.println("\nInformações da 9ª pessoa: \nNome: " + nomes[8] + "\nIdade: " + idade[8] + "\nAltura " + altura[8]);
        System.out.println("\nInformações da 10ª pessoa: \nNome: " + nomes[9] + "\nIdade: " + idade[9] + "\nAltura " + altura[9]);
    }
}
