public class FilaArranjo {
    private int[] elementos;
    private int inicio;
    private int fim;
    private int quantidade;

    public FilaArranjo(int tamanho) {
        this.elementos = new int[tamanho];
        this.inicio = 0;
        this.fim = 0;
        this.quantidade = 0;
    }

    public void inserirElemento(int valor) {
        if(quantidade == elementos.length) {
            System.out.println("Fila cheia!");
            return;
        }

        elementos[fim] = valor;
        fim = (fim + 1) % elementos.length;
        quantidade++;
    }

    public void removerElemento() {
        if(quantidade == 0) {
            System.out.println("Fila vazia!");
            return;
        }

        inicio = (inicio + 1) % elementos.length;
        quantidade--;
    }

    public void exibirFila() {
        if(quantidade == 0) {
            System.out.println("Fila vazia!");
            return;
        }

        for(int i = 0; i < quantidade; i++) {
            System.out.println(elementos[(inicio + 1) % elementos.length]);
        }
    }

    public int tamanhoFila() {
        return quantidade;
    }

    public boolean procurarElemento(int valor) {
        for(int i = 0; i < quantidade; i++) {
            if(elementos[(inicio + i) % elementos.length] == valor) {
                return true;
            }
        }

        return false;
    }
}
