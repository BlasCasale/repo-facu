package ar.edu.unlp.info.oo1.ejercicio29;

import java.util.Date;

public class Compra {
	private double monto;
	private Date fecha;

	public Compra(double unMonto) {
		monto = unMonto;
		fecha = new Date();
	}
}
