public class FilaReferencia {
    private Node inicio;
    private Node fim;
    private int quantidade;

    public FilaReferencia() {
        this.inicio = null;
        this.fim = null;
        this.quantidade = 0;
    }

    public void inserirElemento(int valor) {
        Node novo = new Node(valor);

        if(inicio == null) {
            inicio = fim = novo;
        } else {
            fim.proximo = novo;
            fim = novo;
        }

        quantidade++;
    }

    public void removerElemento() {
        if(inicio == null) {
            System.out.println("Fila vazia!");
            return;
        }

        inicio = inicio.proximo;

        if(inicio == null) {
            fim = null;
        }

        quantidade--;
    }

    public void exibirFila() {
        if(inicio == null) {
            System.out.println("Fila vazia!");
            return;
        }

        Node aux = inicio;

        while(aux != null) {
            System.out.println(aux.valor);
            aux = aux.proximo;
        }
    }

    public int tamanhoFila() {
        return quantidade;
    }

    public boolean procurarElemento(int valor) {
        Node aux = inicio;

        while(aux != null) {
            if(aux.valor == valor) {
                return true
            }

            aux = aux.proximo;
        }

        return false;
    }
}
