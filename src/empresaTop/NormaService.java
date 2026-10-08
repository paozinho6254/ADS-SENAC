package empresaTop;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class NormaService {
	
	private ArrayList<Norma> normas = new ArrayList<>();
	
	public NormaService() {
	
	}
	
	public Norma criarNorma(Scanner input, String titulo) {
		System.out.println("Digite a data de criação da Norma(DD/MM/YYYY): ");
		String dataCricaoString = input.next();
		LocalDate dataCriacaoNorma = LocalDate.parse(dataCricaoString);
		System.out.println("Digite o orgão normativo: ");
		String orgaoNormativoNorma = input.next();
		System.out.println("Digite a versão da Norma: ");
		String versaoNorma = input.next();
		
		Norma norma = new Norma(titulo, dataCriacaoNorma, orgaoNormativoNorma, versaoNorma);
		return norma;
	}
	
	public AnexoTecnico criarAnexoTecnico(Scanner input){
		System.out.println("Digite o título do Anexo: ");
		String tituloAnexo = input.next();
		System.out.println("Digite a data de criação do Anexo(DD/MM/YYYY): ");
		String dataCriacaoString = input.next();
		LocalDate dataCricaoAnexo = LocalDate.parse(dataCriacaoString);
		System.out.println("Digite o tema do Anexo: ");
		String tema = input.next();
		AnexoTecnico anexo = new AnexoTecnico(tituloAnexo, dataCricaoAnexo, tema);
		return anexo;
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
		System.out.println(normas);
	}
	
}
