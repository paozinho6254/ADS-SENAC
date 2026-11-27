package EAD.estruturaDados.lanchonete;

public class Pedido {
    private int numero;
    private String nomeCliente;
    private String itens;

    public Pedido(int numero, String nomeCliente, String itens) {
        this.numero = numero;
        this.nomeCliente = nomeCliente;
        this.itens = itens;
    }

    public int getNumero() {
        return numero;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public String getItens() {
        return itens;
    }

    @Override
    public String toString() {
        return String.format("Pedido #%d | Cliente: %s | Itens: %s", numero, nomeCliente, itens);
    }
}