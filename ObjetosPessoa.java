package poo;

public class ObjetosPessoa {

	public static void main(String[] args) {
		// Criando objeto da classe Pessoa
		Pessoa pessoa1 = new Pessoa();
		Pessoa pessoa2 = new Pessoa();

// OBJETO 1
		pessoa1.setNome("Tom Cruise");
		pessoa1.setIdade(60);
		pessoa1.setEndereco("California,USA");
		pessoa1.setProfissao("Ator");
		pessoa1.setcpf("123.456.789.00");
		pessoa1.setrg("12.345.678-9");
//OBJETO 2
		pessoa2.setNome("Messi");
		pessoa2.setIdade(39);
		pessoa2.setEndereco("Miami,USA");
		pessoa2.setProfissao("Jogador de futebol");
		pessoa2.setcpf("123.456.789.00");
		pessoa2.setrg("12.345.678-9");
// chamando o método get() para apresentar os objetos 
		System.out.println("-----OBJETO1-----");
		System.out.println(pessoa1.getNome());
		System.out.println(pessoa1.getIdade());
		System.out.println(pessoa1.getEndereco());
		System.out.println(pessoa1.getProfissao());
		System.out.println(pessoa1.getcpf());
		System.out.println(pessoa1.getrg());

		System.out.println("-----OBJETO2-----");
		System.out.println(pessoa2.getNome());
		System.out.println(pessoa2.getIdade());
		System.out.println(pessoa2.getEndereco());
		System.out.println(pessoa2.getProfissao());
		System.out.println(pessoa2.getcpf());
		System.out.println(pessoa2.getrg());

	}

}
