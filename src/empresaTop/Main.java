package empresaTop;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		NormaService ns = new NormaService();
		Scanner input = new Scanner(System.in);
		
		while(true) {
			System.out.print("Digite o título da Norma: ");
			String tituloNorma = input.nextLine();
			
			if(tituloNorma.equals("Fim") || tituloNorma.equals("fim")) {
				break;
			}
			Norma norma = ns.criarNorma(input, tituloNorma);
			while(true) {
				AnexoTecnico anexo = ns.criarAnexoTecnico(input);
				if(anexo == null) {
					break;
				}
				norma.addAnexo(anexo);
			}
			
			if(!norma.equals(null)) ns.addNorma(norma);
		}
		
		ns.normaTodas();
		
		
	}

}
