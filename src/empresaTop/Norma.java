package empresaTop;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Norma {
	
	private ArrayList<AnexoTecnico> anexos = new ArrayList<>();
	private String titulo;
	private LocalDate dataCriacao;
	private String orgaoNormativo;
	private String versao;
	
	DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	
	public Norma() {
		
	}

	public Norma(String titulo, LocalDate dataCriacao, String orgaoNormativo, String versao) {
		this.titulo = titulo;
		this.dataCriacao = dataCriacao;
		this.orgaoNormativo = orgaoNormativo;
		this.versao = versao;
	}
	
	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public LocalDate getDataCriacao() {
		return dataCriacao;
	}

	public void setDataCriacao(LocalDate dataCriacao) {
		this.dataCriacao = dataCriacao;
	}

	public String getOrgaoNormativo() {
		return orgaoNormativo;
	}

	public void setOrgaoNormativo(String orgaoNormativo) {
		this.orgaoNormativo = orgaoNormativo;
	}

	public String getVersao() {
		return versao;
	}

	public void setVersao(String versao) {
		this.versao = versao;
	}

	public void addAnexo(AnexoTecnico anexo) {
		anexos.add(anexo);
		System.out.println("Anexo adicionado!");
	}
	
	public void writeArray(ArrayList<AnexoTecnico> anexos) {
		for(AnexoTecnico anexo : anexos) {
			System.out.println("Anexo "+(anexos.indexOf(anexo)+1)+"\n");
			System.out.println(anexo);
		}
	}
	
	@Override
	public String toString() {
		return "Titulo: "+titulo+"\n"
				+ "Data de criação: "+dataCriacao+"\n"
						+ "Orgão normativo: "+orgaoNormativo+"\n"
								+ "Versão: "+versao+"\n" ;
	}
	
	
}
