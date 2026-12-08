package ar.edu.unlp.info.oo1.ejercicio17;

import java.util.ArrayList;
import java.util.List;

public class ClienteDeCorreo {
	private Carpeta inbox;
	private List<Carpeta> carpetas;

	public ClienteDeCorreo() {
		inbox = new Carpeta("inbox");
		carpetas = new ArrayList<Carpeta>();
		carpetas.add(inbox);
	}

	public void recibir(Email email) {
		inbox.addEmail(email);
	}

	public int getCantidadEmails() {
		return carpetas.stream().mapToInt(Carpeta::getCantidadEmails).sum();
	}

	public int espacioOcupado() {
		return carpetas.stream().mapToInt(Carpeta::calcularTamañoTotal).sum();
	}

	public Email buscar(String string) {
		return carpetas.stream().map(carpeta -> carpeta.buscarEmail(string)).filter(email -> email != null).findFirst()
				.orElse(null);
	}
	
}
