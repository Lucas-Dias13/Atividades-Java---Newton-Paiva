public class Exercicio10 {
    public static int contagem(String[] vetor, String busca) {

        int contador = 0;

        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i].equals(busca)) {
                contador++;
            }
        }
        return contador;
    }

    public static void main(String[] args) {

        String[] vetor = {"casado", "solteiro", "namorando", "solteiro", "namorando", "solteiro", "casado", "casado", "solteiro", "namorando"};
        String busca = "casado";
        int resultado = contagem(vetor, busca);

        System.out.println("\nA String '" + busca + "' aparece " + resultado + " vezes no vetor.");
    }
}
