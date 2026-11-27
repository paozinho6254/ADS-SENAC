package EAD.estruturaDados.array;

public class VetorManual {
    private int[] elementos;
    private int tamanho;

    public VetorManual(int capacidade) {
        this.elementos = new int[capacidade];
        this.tamanho = 0;
    }

    public boolean inserirNoFinal(int elemento) {
        if (estaCheio()) {
            return false;
        }
        elementos[tamanho] = elemento;
        tamanho++;
        return true;
    }

    public boolean inserirNaPosicao(int posicao, int elemento) {
        if (estaCheio()) {
            System.out.println("Erro: O vetor está cheio! Não é possível inserir.");
            return false;
        }
        if (posicao < 0 || posicao > tamanho) {
            System.out.println("Erro: Posição inválida! Informe um índice entre 0 e " + tamanho + ".");
            return false;
        }

        for (int i = tamanho; i > posicao; i--) {
            elementos[i] = elementos[i - 1];
        }

        elementos[posicao] = elemento;
        tamanho++;
        return true;
    }

    public int pesquisarPorElemento(int elemento) {
        for (int i = 0; i < tamanho; i++) {
            if (elementos[i] == elemento) {
                return i;
            }
        }
        return -1;
    }

    public Integer pesquisarPorPosicao(int posicao) {
        if (posicao < 0 || posicao >= tamanho) {
            return null;
        }
        return elementos[posicao];
    }

    public boolean excluirPorElemento(int elemento) {
        int posicao = pesquisarPorElemento(elemento);
        if (posicao == -1) {
            return false;
        }
        return excluirPorPosicao(posicao);
    }

    public boolean excluirPorPosicao(int posicao) {
        if (posicao < 0 || posicao >= tamanho) {
            return false;
        }

        for (int i = posicao; i < tamanho - 1; i++) {
            elementos[i] = elementos[i + 1];
        }

        tamanho--;
        return true;
    }

    public void imprimir() {
        if (tamanho == 0) {
            System.out.println("O vetor está vazio.");
            return;
        }

        System.out.print("Elementos do vetor: [ ");
        for (int i = 0; i < tamanho; i++) {
            System.out.print(elementos[i]);
            if (i < tamanho - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" ] (Ocupação: " + tamanho + "/" + elementos.length + ")");
    }

    public boolean estaCheio() {
        return tamanho == elementos.length;
    }

    public int getTamanho() {
        return tamanho;
    }
}