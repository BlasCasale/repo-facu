package ar.edu.unlp.info.oo1.ejercicio25;

import java.util.Objects;

public class Jugador {
	private String nombre;
	private String apellido;

	public Jugador(String unNombre, String unApellido) {
		nombre = unNombre;
		apellido = unApellido;
	}

	public String getNombre() {
		return nombre;
	}

	public String getApellido() {
		return apellido;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;

		if (o == null)
			return false;

		Jugador jugador = (Jugador) o;
		return Objects.equals(apellido, jugador.getApellido()) && Objects.equals(nombre, jugador.getNombre());
	}

	@Override
	public int hashCode() {
		return Objects.hash(nombre, apellido);
	}

}
