package EAD.estruturaDados.lanchonete;

public class FilaPedidos {
    private No inicio;
    private No fim;
    private int tamanho;

    public FilaPedidos() {
        this.inicio = null;
        this.fim = null;
        this.tamanho = 0;
    }

    // Operação ENQUEUE: insere um novo pedido no final da fila
    public void enqueue(Pedido novoPedido) {
        No novoNo = new No(novoPedido);

        if (estaVazia()) {
            inicio = novoNo;
            fim = novoNo;
        } else {
            fim.proximo = novoNo;
            fim = novoNo;
        }
        tamanho++;
    }

    // Operação DEQUEUE: remove e retorna o pedido mais antigo (início da fila)
    public Pedido dequeue() {
        if (estaVazia()) {
            return null;
        }

        Pedido pedidoAtendido = inicio.pedido;
        inicio = inicio.proximo;

        if (inicio == null) {
            fim = null; // A fila ficou vazia após a remoção
        }

        tamanho--;
        return pedidoAtendido;
    }

    // Operação de EXIBIÇÃO: percorre do início ao fim mostrando a ordem de atendimento
    public void exibirFila() {
        if (estaVazia()) {
            System.out.println("Nenhum pedido aguardando na fila no momento.");
            return;
        }

        System.out.println("\n--- PEDIDOS NA FILA DE PREPARO (" + tamanho + " aguardando) ---");
        No atual = inicio;
        int posicao = 1;

        while (atual != null) {
            String status = (posicao == 1) ? " [PRÓXIMO A SER ATENDIDO]" : "";
            System.out.println(posicao + "º -> " + atual.pedido + status);
            atual = atual.proximo;
            posicao++;
        }
    }

    public boolean estaVazia() {
        return inicio == null;
    }
}