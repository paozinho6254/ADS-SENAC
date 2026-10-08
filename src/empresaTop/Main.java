package empresaTop;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		NormaService ns = new NormaService();
		Scanner input = new Scanner(System.in);
		
		while(true) {
			System.out.println("Digite o título da Norma: ");
			String titulo = input.nextLine();
			
			if(titulo.equals("Fim") || titulo.equals("fim")) {
				break;
			}
			Norma norma = ns.criarNorma(input, titulo);
			while(true) {
				AnexoTecnico anexo = ns.criarAnexoTecnico(input);
				
				break; 
			}
			norma.addAnexo(anexo);
			ns.addNorma(norma);

		}
		
		
		
		
	}

}
