package ar.edu.unlp.oo1.ejercicio28;

import java.util.Date;

public class LibroImpreso extends Material {
	private String autor;
	private String ubicacion;

	public LibroImpreso(String titulo, Date fechaIncorporacion, String unAutor, String unaUbicacion) {
		super(titulo, fechaIncorporacion);
		autor = unAutor;
		ubicacion = unaUbicacion;
	}
}
