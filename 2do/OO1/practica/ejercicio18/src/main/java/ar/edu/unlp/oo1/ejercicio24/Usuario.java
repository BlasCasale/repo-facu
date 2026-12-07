package ar.edu.unlp.oo1.ejercicio24;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
	private String nombreCompleto;
	private String domicilio;
	private List<Orden> ordenes;

	public Usuario(String unNombreCompleto, String unDomicilio) {
		nombreCompleto = unNombreCompleto;
		domicilio = unDomicilio;
		ordenes = new ArrayList<Orden>();
	}

	public String getDomicilio() {
		return domicilio;
	}

	public void agregarOrden(Orden orden) {
		ordenes.add(orden);
	}

	public List<Orden> getOrdenes() {
		List<Orden> copia = new ArrayList<Orden>();

		for (Orden orden : ordenes) {
			copia.add(orden);
		}
		return copia;
	}
}
