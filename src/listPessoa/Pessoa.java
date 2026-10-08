package listPessoa;

public class Pessoa {

	private Integer idade;
	private char sexo;
	
	Pessoa(){
		//
	};
	
	Pessoa(Integer idade, char sexo){
		this.idade = idade;
		this.sexo = sexo;
	}

	public Integer getIdade() {
		return idade;
	}

	public void setIdade(Integer idade) {
		this.idade = idade;
	}

	public char getSexo() {
		return sexo;
	}

	public void setSexo(char sexo) {
		this.sexo = sexo;
	}
	
}
