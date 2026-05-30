public class ListaEncadeada {

    private int[] elementos;
    private int[] proximo;
    private int inicio;
    private int aux;
    private int capacidade;

    public ListaEncadeada(int capacidade) {
        this.capacidade = capacidade;
        elementos = new int[capacidade];
        proximo = new int[capacidade];

        for(int i = 0; i < capacidade - 1; i++) {
            proximo[i] = i + 1;
        }

        proximo[capacidade - 1] = -1;
        inicio = -1;
        aux = 0;
    }

    public void listaVazia() {
        for(int i = 0; i < capacidade - 1; i++) {
            proximo[i] = i + 1;
        }

        proximo[capacidade - 1] = -1;
        inicio = -1;
        aux = 0;
    }

    public void inserirInicio(int valor) {
        if(aux == -1) {
            System.out.println("Lista cheia!");
            return;
        }

        int novo = aux;
        aux = proximo[aux];
        elementos[novo] = valor;
        proximo[novo] = inicio;
        inicio = novo;
    }

    public void inserirFim(int valor) {
        if(aux == -1) {
            System.out.println("Lista cheia!");
            return;
        }

        int novo = aux;
        aux = proximo[aux];
        elementos[novo] = valor;
        proximo[novo] = -1;

        if(inicio == -1) {
            inicio = novo;
        } else {
            int atual = inicio;
            while(proximo[atual] != -1) {
                atual = proximo[atual];
            }
            proximo[atual] = novo;
        }
    }

    public void inserirPosicao(int valor, int posicao) {
        if(aux == -1) {
            System.out.println("Lista cheia!");
            return;
        }
        if(posicao == 0) {
            inserirInicio(valor);
            return;
        }

        int atual = inicio;
        int indice = 0;

        while(atual != -1 && indice < posicao -1) {
            atual = proximo[atual];
            indice++;
        }
        if(atual == -1) {
            System.out.println("Posição inválida!");
            return;
        }

        int novo = aux;
        aux = proximo[aux];
        elementos[novo] = valor;
        proximo[novo] = proximo[atual];
        proximo[atual] = novo;
    }

    public void removerInicio() {
        if(inicio == -1) {
            System.out.println("Lista vazia!");
            return;
        }

        int removido = inicio;
        inicio = proximo[inicio];
        proximo[removido] = aux;
        aux = removido;
    }

    public void removerFim() {
        if(inicio == -1) {
            System.out.println("Lista vazia!");
            return;
        }

        int atual = inicio;
        int anterior = -1;

        while(proximo[atual] != -1) {
            anterior = atual;
            atual = proximo[atual];

        }
        if(anterior == -1) {
            inicio = -1;
        } else {
            proximo[anterior] = -1;
        }

        proximo[atual] = aux;
        aux = atual;
    }

    public void removerPosicao(int posicao) {
        if(inicio == -1) {
            System.out.println("Lista vazia!");
            return;
        }
        if(posicao == 0) {
            removerInicio();
            return;
        }

        int atual = inicio;
        int anterior = -1;
        int indice = 0;

        while(atual != -1 && indice < posicao) {
            anterior = atual;
            atual = proximo[atual];
            indice++;
        }
        if(atual == -1) {
            System.out.println("Posição inválida!");
            return;
        }

        proximo[atual] = aux;
        aux = atual;
    }

    public void removerElemento(int valor) {
        if(inicio == -1) {
            System.out.println("Lista vazia!");
            return;
        }

        int atual = inicio;
        int anterior = -1;

        while(atual != -1 && elementos[atual] != valor) {
            anterior = atual;
            atual = proximo[atual];
        }
        if (atual == -1) {
            System.out.println("Valor não encontrado!");
            return;
        }
        if(anterior == -1) {
            inicio = proximo[atual];
        } else {
            proximo[anterior] = proximo[atual];
        }

        proximo[atual] = aux;
        aux = atual;
    }

    public void exibir() {
        if(inicio == -1) {
            System.out.println("Lista vazia!");
            return;
        }

        int atual = inicio;

        System.out.println("Elementos da lista:");
        while(atual != -1) {
            System.out.println(elementos[atual] + " ");
            atual = proximo[atual];
        }
    }

    public void pesquisarElemento(int valor) {
        int atual = inicio;
        int posicao = 0;

        while(atual != -1) {
            if(elementos[atual] == valor) {
                System.out.println("Valor " + valor + " encontrado na posição " + posicao);
                return;
            }
            atual = proximo[atual];
            posicao++;
        }

        System.out.println("Valor não encontrado na lista!");
    }

    public int tamanho() {
        int atual = inicio;
        int contador = 0;

        while(atual != -1) {
            contador++;
            atual = proximo[atual];
        }

        return contador;
    }
}