package MetodosConstrutores;

public class Consulta {
	private String data;
	private String nomePaciente;
	private String nomeDentista;

	// Construtor padrão é criado mesmo que não esteja explicitado
	public Consulta(String nomeDentista, String data) {
		this.nomeDentista = nomeDentista;
		this.data = data;
		this.nomePaciente = nomePaciente;
	}

	// Método construtor com argumento
	public Consulta(String nomePaciente, String nomeDentista, String data) {
		this.nomePaciente = nomePaciente;
		this.data = data;
		this.nomeDentista = nomeDentista;
	}
	
	// Método construtor com argumento
	public Consulta(String data) {
		this.data = data;
		this.nomeDentista = nomeDentista;
		this.nomePaciente = nomePaciente;
	}
	

	public String getNomePaciente() {
		return nomePaciente;
	}

	public void setNomePaciente(String nomePaciente) {
		this.nomePaciente = nomePaciente;
	}

	public String getNomeDentista() {
		return nomeDentista;
	}

	public void setNomeDentista(String nomeDentista) {
		this.nomeDentista = nomeDentista;
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}
}
