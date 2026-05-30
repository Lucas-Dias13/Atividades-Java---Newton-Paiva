import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int num[] = new int[10];
        boolean verificador[] = new boolean[10];

        for(int i = 0; i < num.length; i++) {
            System.out.println("Digite o " + (i + 1) + "º número inteiro");
            num[i] = ler.nextInt();
        }
        for(int i = 0; i < num.length; i++) {
            if(!verificador[i]) {
                int contagem = 0;
                for(int j = 0; j < num.length; j++) {
                    if(num[i] == num[j]) {
                        contagem++;
                        verificador[j] = true;
                    }
                }
                System.out.println("O número " + num[i] + " aparece " + contagem + " vez(es)");
                verificador[i] = true;
            }
        }
    }
}
