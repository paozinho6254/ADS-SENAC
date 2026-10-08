package listPessoa;

import java.util.ArrayList;

public class ServicoPessoa {

	ArrayList<Pessoa> pessoas = new ArrayList<>();
	
	public void addPeople(Integer idade, char sexo) {
		pessoas.add(new Pessoa(idade, sexo));
	}
	
	public void percSexo() {
		
		for(Pessoa pessoa : pessoas) {
			
		}
	}
}
