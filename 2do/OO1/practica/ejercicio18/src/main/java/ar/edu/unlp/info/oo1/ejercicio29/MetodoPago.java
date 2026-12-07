package ar.edu.unlp.info.oo1.ejercicio29;

import java.util.ArrayList;
import java.util.List;

public abstract class MetodoPago {
	private String numero;
	protected List<Compra> compras;

	public MetodoPago(String unNumero) {
		numero = unNumero;
		compras = new ArrayList<Compra>();
	}

	public abstract boolean autorizarPago(double monto);

	public abstract void pagar(double monto);
}
