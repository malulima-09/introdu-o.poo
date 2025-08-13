package poo;

public class ObjetosCarro {

	public static void main(String[] args) {
		Carro carro1 = new Carro();
		Carro carro2 = new Carro();

// OBJETO 1
		carro1.setmarca("Chevrolet");
		carro1.setplaca("DYD2F34");
		carro1.setcor("Prata");
		carro1.setacentos(5);
		
//OBJETO  2
		carro2.setmarca("Fiat");
		carro2.setplaca("DYD2F34");
		carro2.setcor("Cinza");
		carro2.setacentos(4);
// chamando o método get() para apresentar os objetos 
		System.out.println("-----OBJETO1-----");
		System.out.println(carro1.getMarca());
		System.out.println(carro1.getplaca());
		System.out.println(carro1.getcor());
		System.out.println(carro1.getacentos());
		System.out.println(carro1.acelerar());
		
		System.out.println("-----OBJETO2-----");
		System.out.println(carro2.getMarca());
		System.out.println(carro2.getplaca());
		System.out.println(carro2.getcor());
		System.out.println(carro2.getacentos());
		
		
		
		
		
		

	}

}
