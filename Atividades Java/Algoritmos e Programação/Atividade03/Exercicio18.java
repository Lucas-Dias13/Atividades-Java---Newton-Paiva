import java.util.Scanner;

public class Exercicio18 {
    public static void main(String[] args) {

        String nome;
        double peso, altura, imc;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite o seu nome");
        nome = ler.nextLine();
        System.out.println("Quantos quilos você pesa?");
        peso = ler.nextDouble();
        System.out.println("Qual a sua altura?");
        altura = ler.nextDouble();

        imc = peso / (altura * altura);

        if (imc < 20)
        {
            System.out.printf("Paciente %s, seu IMC está em %.2f e dentro da faixa de risco você está abaixo do peso!\n", nome, imc);
        }
        else if (imc >= 20 && imc <= 24.9)
        {
            System.out.printf("Paciente %s, seu IMC está em %.2f e dentro da faixa de risco você está com o peso normal.\n", nome, imc);
        }
        else if (imc >= 25 && imc <= 29.9)
        {
            System.out.printf("Paciente %s, seu IMC está em %.2f e dentro da faixa de risco você está com excesso de peso!\n", nome, imc);
        }
        else if (imc >= 30 && imc <= 34.9)
        {
            System.out.printf("Paciente %s, seu IMC está em %.2f e dentro da faixa de risco você está diagnosticado com obesidade!\n", nome, imc);
        }
        else
        {
            System.out.printf("Paciente %s, seu IMC está em %.2f e dentro da faixa de risco você está diagnosticado com obesidade mórbida!\n");
        }

    }
}
