package MetodosConstrutores;

public class PessoaSobrecargaExemplo { //EXEMPLO DE SOBRECARGA

	private String nome;
	private int idade;
	
	

	public PessoaSobrecargaExemplo() {
		nome = "Não informado";
		idade = 0;
	}

	public PessoaSobrecargaExemplo(String nome, int idade) {
		this.nome = nome;
		this.idade = idade;
	}
}
