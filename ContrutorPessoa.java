package MetodosConstrutores;

public class ContrutorPessoa {

	public static void main(String[] args) {
		Pessoa jogador1 = new Pessoa();
		Pessoa jogador2 = new Pessoa("Messi", 36);
		Pessoa jogador3 = new Pessoa("Neymar", 37);
		Pessoa jogador4 = new Pessoa("CR7", 40);

		System.out.println("JOGADORES : ");

		System.out.println("-------MESSI------");
		System.out.println(jogador2.getNome());
		System.out.println(jogador2.getIdade());

		System.out.println("-------NEYMAR------");
		System.out.println(jogador3.getNome());
		System.out.println(jogador3.getIdade());

		System.out.println("-------CR7------");
		System.out.println(jogador4.getNome());
		System.out.println(jogador4.getIdade());

	}

}
