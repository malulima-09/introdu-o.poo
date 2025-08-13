package poo;

public class carrinhoComputador {

	public static void main(String[] args) {
		carrinho carro1 = new carrinho();
		carrinho carro2 = new carrinho();

// OBJETO 1
		carro1.setmarca("Tes");
		carro1.setcapacidade("35 computadores");
		carro1.setcor("cinza");
		carro1.setaltura("100cm");
// OBJETO 2
		carro2.setmarca("Power Cart");
		carro2.setcapacidade("34 computadores");
		carro2.setcor("verde");
		carro2.setaltura("120cm");
		
// chamando o método get() para apresentar os objetos 

		System.out.println("-----OBJETO1-----");
		System.out.println(carro1.getmarca());
		System.out.println(carro1.getcapacidade());
		System.out.println(carro1.getcor());
		System.out.println(carro1.getaltura());
		
		System.out.println("-----OBJETO2-----");
		System.out.println(carro2.getmarca());
		System.out.println(carro2.getcapacidade());
		System.out.println(carro2.getcor());
		System.out.println(carro2.getaltura());
	}
}