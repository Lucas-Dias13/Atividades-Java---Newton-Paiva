public class Exercicio04 {
    public static void main(String[] args){

        double[] numeros = {17.42, 3.89, 25.66, 11.03, 28.75, 6.58, 13.21, 22.94};
        double soma = 0, media = 0;

        for (int i = 0; i < numeros.length; i++) {
            soma += numeros[i];
        }

        media = soma / 8;
        System.out.printf("\nA média aritmética dos elementos dos vetor será de: %.2f\n", media);
    }
}
