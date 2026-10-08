package empresaTop;

import java.time.LocalDate;
import java.util.Date;

import javax.swing.JOptionPane;

public class AnexoTecnico {

	private String titulo;
	private LocalDate dataCriacao;
	private String tema;
	
	public AnexoTecnico() {
		
	}
	
	public AnexoTecnico(String titulo, LocalDate dataCriacao, String tema) {
		this.titulo = titulo;
		this.dataCriacao = dataCriacao;
		this.tema = tema;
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

	public String getTema() {
		return tema;
	}

	public void setTema(String tema) {
		this.tema = tema;
	}

	@Override
	public String toString() {
		return "Anexo: "+titulo+"\n"
				+ "Data de criação: "+dataCriacao+"\n"
						+ "Tema: "+tema+"\n";
	}
	
}
