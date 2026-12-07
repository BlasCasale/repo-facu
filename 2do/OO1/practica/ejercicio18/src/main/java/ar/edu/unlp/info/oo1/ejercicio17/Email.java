package ar.edu.unlp.info.oo1.ejercicio17;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Email {
	private String titulo;
	private String cuerpo;
	private String fecha;
	private List<Archivo> adjuntos;

	public Email(String unTitulo, String unCuerpo) {
		titulo = unTitulo;
		cuerpo = unCuerpo;
		LocalDate date = LocalDate.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		fecha = date.format(formatter);
		adjuntos = new ArrayList<Archivo>();
	}

	public String getTitulo() {
		return titulo;
	}

	public String getCuerpo() {
		return cuerpo;
	}

	public String getFecha() {
		return fecha;
	}

	public List<Archivo> getArchivos() {
		return adjuntos;
	}

	public void add(Archivo arch) {
		adjuntos.add(arch);
	}

	public int getSize() {
		return adjuntos.size();
	}

	private int getLengthCuerpo() {
		return cuerpo.length();
	}

	private int getLengthTitulo() {
		return titulo.length();
	}

	public int calcularTamañoAdjuntos() {
		return adjuntos.stream().mapToInt(Archivo::tamaño).sum();
	}

	public int getTamaño() {
		return calcularTamañoAdjuntos() + getLengthCuerpo() + getLengthTitulo();
	}

	public boolean contieneTituloOCuerpo(String string) {
		return titulo.toLowerCase().contains(string.toLowerCase())
				|| cuerpo.toLowerCase().contains(string.toLowerCase());
	}
}
