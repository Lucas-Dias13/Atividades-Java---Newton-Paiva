public class Pilha {
    private Node topo;

    public Pilha() {
        this.topo = null;
    }

    public void criarPilha() {
        topo = null;
    }

    public void inserirElemento(int valor) {
        Node novo = new Node(valor);

        novo.proximo = topo;
        topo = novo;
    }

    public void removerElemento() {
        if(topo == null) {
            System.out.println("Pilha vazia!");
            return;
        }

        topo = topo.proximo;
    }

    public void exibirPilha() {
        if(topo == null) {
            System.out.println("Pilha vazia!");
            return;
        }

        Node aux = topo;

        while(aux != null) {
            System.out.println(aux.valor);
            aux = aux.proximo;
        }
    }

    public int quantidadeElementos() {
        int contador = 0;
        Node aux = topo;

        while(aux != topo) {
            contador++;
            aux = aux.proximo;
        }

        return contador;
    }
}
