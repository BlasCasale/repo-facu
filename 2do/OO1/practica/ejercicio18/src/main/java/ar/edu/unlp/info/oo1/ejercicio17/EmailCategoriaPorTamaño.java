package ar.edu.unlp.info.oo1.ejercicio17;

public class EmailCategoriaPorTamaño {
	private int pequeño;
	private int mediano;
	private int grande;

	public EmailCategoriaPorTamaño() {
		pequeño = 0;
		mediano = 0;
		grande = 0;
	}

	public void sumarPorCategoria(int tamaño) {
		if (tamaño <= 300) {
			pequeño++;
		} else if (tamaño <= 500) {
			mediano++;
		} else {
			grande++;
		}
	}

	public int getPequeño() {
		return pequeño;
	}

	public int getMediano() {
		return mediano;
	}

	public int getGrande() {
		return grande;
	}
}
