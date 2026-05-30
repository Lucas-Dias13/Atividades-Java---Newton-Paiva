import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {

        double capacidadeTanque, litrosAbastecidos, quilometragem, consumo, autonomia;

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite a capacidade máxima do tanque em litros");
        capacidadeTanque = ler.nextDouble();
        System.out.println("Digite a quantidade de litros abastecidos");
        litrosAbastecidos = ler.nextDouble();
        System.out.println("Digite a quilometragem percorrida desde o último abastecimento");
        quilometragem = ler.nextDouble();
        consumo = quilometragem / litrosAbastecidos;
        autonomia = capacidadeTanque * consumo;

        System.out.println("O consumo do veículo foi de " + consumo + " quilômetros por litro e a autonomia de " + autonomia + " quilômetros");

    }
}
