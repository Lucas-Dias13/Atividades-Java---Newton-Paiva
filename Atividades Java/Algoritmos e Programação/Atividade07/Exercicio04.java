public class Exercicio04 {
    public static void main(String[] args) {

        double[][] temperatura = {{21.5, 20.3, 19.7}, {20.7, 19.2, 19.6}, {20.1, 19.5, 18.8}, {22.7, 21.9, 20.3},
                {23.5, 22.6, 19,3}, {23.7, 22.1, 19.9}, {23.8, 22.9, 19.2}};
        double maiorTemperatura = temperatura[0][0];
        int diaMaior = 0;
        int bairroMaior = 0;

        for (int bairro = 0; bairro < 3; bairro++) {
            double soma = 0;
            for (int dia = 0; dia < 7; dia++) {
                soma += temperatura[dia][bairro];
            }
            double media = soma / 7;
            System.out.printf("\nMédia de temperatura na semana do bairro %d: %.2f°C", bairro + 1, media);
        }
        for (int dia = 0; dia < 7; dia++) {
            for (int bairro = 0; bairro < 3; bairro++) {
                if (temperatura[dia][bairro] > maiorTemperatura) {
                    maiorTemperatura = temperatura[dia][bairro];
                    diaMaior = dia;
                    bairroMaior = bairro;
                }
            }
        }
        System.out.printf("\n\nMaior temperatura registrada: %.2f°C \nDia: %d \nBairro: %d\n", maiorTemperatura, diaMaior + 1, bairroMaior + 1);
    }
}
