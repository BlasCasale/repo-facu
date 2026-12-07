package ar.edu.unlp.oo1.ejercicio28;

import java.util.Date;

public class LibroDigital extends Material implements Descargable {
	private String autor;
	private String nombreArchivo;
	private double pesoArchivoMB;

	public LibroDigital(String titulo, Date fechaIncorporacion, String unAutor, String unNombreArchivo,
			double unPesoArchivoMB) {
		super(titulo, fechaIncorporacion);
		autor = unAutor;
		nombreArchivo = unNombreArchivo;
		pesoArchivoMB = unPesoArchivoMB;
	}

	@Override
	public String enlaceDeDescarga() {
		return "https://biblioteca.example.org/descargas/libros/" + nombreArchivo;
	}

	@Override
	public double tamañoEnMB() {
		return pesoArchivoMB;
	}
}
