package ar.edu.unlp.oo1.ejercicio24;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Orden {
	private LocalDate fecha;
	private String domicilio;
	protected List<Producto> productos;

	public Orden(LocalDate unaFecha, String unDomicilio) {
		fecha = unaFecha;
		domicilio = unDomicilio;
		productos = new ArrayList<Producto>();
	}

	public abstract double calcularCosto();

}
