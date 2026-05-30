public class ListaDuplamenteEncadeada {
    private Node inicio;

    public ListaDuplamenteEncadeada() {
        this.inicio = null;
    }

    public void listaVazia() {
        inicio = null;
    }

    public void inserirInicio(int valor) {
        Node novo = new Node(valor);

        if(inicio == null) {
            inicio = novo;
        } else {
            novo.proximo = inicio;
            inicio.anterior = novo;
            inicio = novo;
        }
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
        novo.anterior = aux;
    }

    public void inserirPosicao(int valor, int posicao) {
        Node novo = new Node(valor);

        if(posicao == 0 || inicio == null) {
            inserirInicio(valor);
            return;
        }

        Node aux = inicio;
        int indice = 0;

        while(aux.proximo != null && indice < posicao - 1) {
            aux = aux.proximo;
            indice++;
        }

        novo.proximo = aux.proximo;
        novo.anterior = aux;

        if(aux.proximo != null) {
            aux.proximo.anterior = novo;
        }

        aux.proximo = novo;
    }

    public void removerInicio() {
        if(inicio == null) {
            System.out.println("Lista vazia!");
            return;
        }
        if(inicio.proximo != null) {
            inicio.proximo.anterior = null;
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

        while(aux.proximo != null) {
            aux = aux.proximo;
        }

        aux.anterior.proximo = null;
    }

    public void removerPosicao(int posicao) {
        if(inicio == null) {
            System.out.println("Lista vazia!");
            return;
        }
        if(posicao == 0) {
            removerInicio();
            return;
        }

        Node aux = inicio;
        int indice = 0;

        while(aux != null && indice < posicao) {
            aux = aux.proximo;
            indice++;
        }
        if(aux == null) {
            System.out.println("Posição inválida!");
            return;
        }
        if(aux.proximo != null) {
            aux.proximo.anterior = aux.anterior;
        }
        if(aux.anterior != null) {
            aux.anterior.proximo = aux.proximo;
        }

        aux.proximo = null;
        aux.anterior = null;
    }

    public void removerElemento(int valor) {
        if(inicio == null) {
            System.out.println("Lista vazia!");
            return;
        }

        Node aux = inicio;

        while(aux != null && aux.valor != valor) {
            aux = aux.proximo;
        }
        if(aux == null) {
            System.out.println("Valor não econtrado");
            return;
        }
        if(aux.proximo != null) {
            aux.proximo.anterior = aux.anterior;
        } else {
            inicio = aux.proximo;
        }

        aux.proximo = null;
        aux.anterior = null;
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
        if(inicio == null) {
            System.out.println("Lista vazia!");
            return;
        }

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

        System.out.println("Valor não encontrado na lista!");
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