package ar.edu.unlp.info.oo1.ejercicio17;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import ar.edu.unlp.info.oo1.ejercicio25.BagImpl;

public class Carpeta {
	private String nombre;
	private List<Email> emails;
	private BagImpl<String> fechas;

	public Carpeta(String unNombre) {
		nombre = unNombre;
		emails = new ArrayList<Email>();
		fechas = new BagImpl<String>();
	}

	public List<Email> getEmails() {
		return emails;
	}

	public String getNombre() {
		return nombre;
	}

	public void addEmail(Email email) {
		emails.add(email);
		fechas.add(email.getFecha());
	}

	public void remove(Email email) {
		emails.remove(email);
		fechas.removeOccurrence(email.getFecha());
	}

	public int getCantidadEmails() {
		return emails.size();
	}

	public void mover(Email email, Carpeta destino) {
		remove(email);
		destino.addEmail(email);
	}

	public int calcularTamañoTotal() {
		return emails.stream().mapToInt(Email::getTamaño).sum();
	}

	public Email buscarEmail(String string) {
		return emails.stream().filter(emails -> emails.contieneTituloOCuerpo(string)).findFirst().orElse(null);
	}

	public EmailCategoriaPorTamaño cantidadMailPorCategoria() {
		EmailCategoriaPorTamaño categoriaPorTamaño = new EmailCategoriaPorTamaño();

		emails.stream().forEach(email -> categoriaPorTamaño.sumarPorCategoria(email.getTamaño()));

		return categoriaPorTamaño;
	}

	public String reportePorDiaDeMails() {
		StringBuilder reporte = new StringBuilder();
		Set<String> fechaSet = new HashSet<String>(fechas);

		fechaSet.forEach(fecha -> {
			reporte.append(fecha).append(" - ").append(fechas.occurrencesOf(fecha)).append(" emails \n");
		});

		return reporte.toString();
	}
}
