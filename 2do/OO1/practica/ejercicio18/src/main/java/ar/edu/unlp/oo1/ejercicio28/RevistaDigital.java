package ar.edu.unlp.oo1.ejercicio28;

import java.util.Date;

public class RevistaDigital extends Material implements Descargable {
	private int numero;
	private String nombreArchivo;
	private double pesoArchivoMB;

	public RevistaDigital(String titulo, Date fechaIncorporacion, int unNumero, String unNombreArchivo,
			double unPesoArchivoMB) {
		super(titulo, fechaIncorporacion);
		numero = unNumero;
		nombreArchivo = unNombreArchivo;
		pesoArchivoMB = unPesoArchivoMB;
	}

	@Override
	public String enlaceDeDescarga() {
		return "https://biblioteca.example.org/descargas/revistas/" + nombreArchivo;
	}

	@Override
	public double tamañoEnMB() {
		return pesoArchivoMB;
	}

}
