package poo;

public class Carro {

	String marca;
	String placa;
	String cor;
	int acentos;

	public String getMarca() {
		return marca;
	}

	public void setmarca(String marca) {
		this.marca = marca;
	}

	public String getplaca() {
		return placa;
	}

	public void setplaca(String placa) {
		this.placa = placa;
	}

	public String getcor() {
		return cor;
	}

	public void setcor(String cor) {
		this.cor = cor;
	}

	public int getacentos() {
		return acentos;
	}

	public void setacentos(int acentos) {
		this.acentos = acentos;
	}
	public String acelerar() {
		return"Acelerando";
	}
	public String estacionar() {
		return"Estacionar";
	}
	public String acionarLimapador() {
	    return"Limpador ligado";
	}
	public int acionarTurbo() {
		return 125;
	}
	
	}
