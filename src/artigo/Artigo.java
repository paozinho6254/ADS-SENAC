package artigo;

public class Artigo {
	
	private String nome;
	private double preco;
	private double precoTotal;
	private double descontoPercent;

	
	public Artigo(String nome, double preco, double descontoPercent) {
		this.nome = nome;
		this.preco = preco;
		this.descontoPercent = descontoPercent;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	public double getDescontoPercent() {
		return descontoPercent;
	}

	public void setDescontoPercent(double descontoPercent) {
		this.descontoPercent = descontoPercent;
	}

	public double getPrecoTotal() {
		return precoTotal + (preco*(descontoPercent / 100));
	}
	
	@Override
	public String toString() {
		return "Título do artigo: "
				+ getNome()
				+ "\nPreço do artigo: R$"
				+ getPreco()
				+ "\nValor do desconto: "
				+ getDescontoPercent()
				+ "\nPreço ajustado com desconto: R$"
				+ getPrecoTotal();
	}
	
}