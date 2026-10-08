package artigo;

public class Pessoa {

	public static void main(String[] args) {
		
		Artigo artigo1 = new Artigo("Caracóis são hemafroditas", 200.00, 20.00);
		Artigo artigo2 = new Artigo("SIGCA", 100.00, 10.00);
		Artigo artigo3 = new Artigo("O novo EspertoPhone é moderno?", 300.00, 15.00);
		
		System.out.println(artigo1);
		System.out.println();
		
		System.out.println(artigo2);
		System.out.println();
		System.out.println(artigo3);
		
	}

}
