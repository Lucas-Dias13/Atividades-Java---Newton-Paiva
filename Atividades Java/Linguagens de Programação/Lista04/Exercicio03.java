public class Exercicio03 {
    public static void main(String[] args) {
        int vetor[] = {1, 2, 3, 4, 5};

        try {
            for(int i = 0; i < vetor.length + 1; i++) {
                System.out.println("Posição [" + i + "]: " + vetor[i]);
            }
        } catch(ArrayIndexOutOfBoundsException e) {
            System.out.println("Erro! Posição inexistente dentro do vetor!");
        }
    }
}
