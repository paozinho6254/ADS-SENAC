package empresaTop;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class NormaService {
	
	private ArrayList<Norma> normas = new ArrayList<>();
	
	DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	
	public NormaService() {
	
	}
	
	public Norma criarNorma(Scanner input, String tituloNorma) {
		System.out.print("Digite a data de criação da Norma(DD/MM/YYYY): ");
		String dataCriacaoString = input.nextLine();
		LocalDate dataCriacaoNorma = LocalDate.parse(dataCriacaoString, fmt1);
		System.out.print("Digite o orgão normativo: ");
		String orgaoNormativoNorma = input.nextLine();
		System.out.print("Digite a versão da Norma: ");
		String versaoNorma = input.nextLine();
		
		Norma norma = new Norma(tituloNorma, dataCriacaoNorma, orgaoNormativoNorma, versaoNorma);
		return norma;
	}
	
	public AnexoTecnico criarAnexoTecnico(Scanner input){
		AnexoTecnico anexo;
		while(true) {
			System.out.print("Digite o título do Anexo: ");
			String tituloAnexo = input.nextLine();
			if(tituloAnexo.equals("Fim") || tituloAnexo.equals("fim")) {
				break;
			}
			System.out.print("Digite a data de criação do Anexo(DD/MM/YYYY): ");
			String dataCriacaoString = input.nextLine();
			LocalDate dataCricaoAnexo = LocalDate.parse(dataCriacaoString, fmt1);
			System.out.print("Digite o tema do Anexo: ");
			String tema = input.nextLine();
			return anexo = new AnexoTecnico(tituloAnexo, dataCricaoAnexo, tema);
		}

		return anexo = null;
	}
	
	public void addNorma(Norma norma) {
		System.out.println("Norma adcionada!");
		normas.add(norma);
	}
	
	public void normaMaisAntiga() {
		for(Norma norma : normas) {
			
		}
	}
	
	public void normaMaisAnexos() {
		for(Norma norma : normas) {
			
		}
	}
	
	public void normaTodas() {
		if(normas.isEmpty()) {
			System.out.println("Não há nenhuma norma registrada!");
		}
		else {
			for(Norma norma : normas) {
				System.out.println("---- Normas ----\n");
				System.out.println("Norma "+(normas.indexOf(norma)+1));
				norma.writeNorma();
			}
		}
	}
	
}
