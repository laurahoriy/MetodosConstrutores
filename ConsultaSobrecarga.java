package MetodosConstrutores;

public class ConsultaSobrecarga {

	public static void main(String[] args) {
		
		Consulta consulta1 = new Consulta("Joao", "Pedro", "segunda" );
		Consulta consulta2 = new Consulta("Lucas", "Maria", "quarta");
		Consulta consulta3 = new Consulta("Ana", "Gabriel", "quinta");
		
		
		System.out.println("------CONSULTA 1------");
		System.out.println(consulta1.getNomePaciente());
		System.out.println(consulta1.getNomeDentista());
		System.out.println(consulta1.getData());
		
		System.out.println("------CONSULTA 2------");
		System.out.println(consulta2.getNomePaciente());
		System.out.println(consulta2.getNomeDentista());
		System.out.println(consulta2.getData());
		
		System.out.println("------CONSULTA 3------");
		System.out.println(consulta3.getNomePaciente());
		System.out.println(consulta3.getNomeDentista());
		System.out.println(consulta3.getData());
		
		
		
	}

}
