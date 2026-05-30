public class ListaEncadeada {
    private Node inicio;

    public ListaEncadeada() {
        this.inicio = null;
    }

    public void listaVazia() {
        this.inicio = null;
    }

    public void iserirInicio(int valor) {
        Node novo = new Node(valor);
        novo.proximo = inicio;
        inicio = novo;
    }

    public void inserirFim(int valor) {
        Node novo = new Node(valor);

        if(inicio == null) {
            inicio = novo;
            return;
        }

        Node aux = inicio;

        while(aux.proximo != null) {
            aux = aux.proximo;
        }

        aux.proximo = novo;
    }

    public void inserirPosicao(int valor, int posicao) {
        Node novo = new Node(valor);

        if(posicao == 0) {
            novo.proximo = inicio;
            inicio = novo;
            return;
        }

        Node aux = inicio;
        int indice = 0;

        while(aux != null && indice < posicao - 1) {
            aux = aux.proximo;
            indice++;
        }
        if(aux == null) {
            inserirFim(valor);
            return;
        }

        novo.proximo = aux.proximo;
        aux.proximo = novo;
    }

    public void removerInicio() {
        if(inicio == null) {
            System.out.println("Lista vazia!");
            return;
        }

        inicio = inicio.proximo;
    }

    public void removerFim() {
        if(inicio == null) {
            System.out.println("Lista vazia!");
            return;
        }
        if(inicio.proximo == null) {
            inicio = null;
            return;
        }

        Node aux = inicio;

        while(aux.proximo.proximo != null) {
            aux = aux.proximo;
        }

        aux.proximo = null;
    }

    public void removerPosicao(int posicao) {
        if(inicio == null) {
            System.out.println("Lista vazia!");
            return;
        }
        if(posicao == 0) {
            inicio = inicio.proximo;
            return;
        }

        Node aux = inicio;
        int indice = 0;

        while(aux.proximo != null && indice < posicao - 1) {
            aux = aux.proximo;
            indice++;
        }
        if(aux.proximo == null) {
            System.out.println("Posição inválida!");
            return;
        }

        aux.proximo = aux.proximo.proximo;
    }

    public void removerElemento(int valor) {
        if(inicio == null) {
            System.out.println("Lista vazia!");
            return;
        }
        if(inicio.valor == valor) {
            inicio = inicio.proximo;
            return;
        }

        Node aux = inicio;

        while(aux.proximo != null && aux.proximo.valor != valor) {
            aux = aux.proximo;
        }
        if(aux.proximo == null) {
            System.out.println("Elemento não encontrado");
            return;
        }

        aux.proximo = aux.proximo.proximo;
    }

    public void exibirLista() {
        if(inicio == null) {
            System.out.println("Lista vazia!");
            return;
        }

        Node aux = inicio;
        System.out.println("Lista:");

        while(aux != null) {
            System.out.print(aux.valor + " ");
            aux = aux.proximo;
        }
    }

    public void pesquisarElemento(int valor) {
        Node aux = inicio;
        int posicao = 0;

        while(aux != null) {
            if(aux.valor == valor) {
                System.out.println("Valor " + valor + " encontrado na posição " + posicao);
                return;
            }

            aux = aux.proximo;
            posicao++;
        }

        System.out.println("Valor não encontrado na lista.");
    }

    public int tamanho() {
        int contador = 0;
        Node aux = inicio;

        while(aux != null) {
            contador++;
            aux = aux.proximo;
        }

        return contador;
    }
}