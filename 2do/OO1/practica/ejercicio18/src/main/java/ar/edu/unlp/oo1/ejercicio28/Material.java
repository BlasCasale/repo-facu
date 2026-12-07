package ar.edu.unlp.oo1.ejercicio28;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public abstract class Material {
	private String titulo;
	private Date fechaIncorporacion;

	public Material(String unTitulo, Date unaFechaIncorporacion) {
		titulo = unTitulo;
		fechaIncorporacion = unaFechaIncorporacion;
	}

	public int antiguedad() {
		LocalDate fechaConvertida = LocalDate.of(fechaIncorporacion.getYear(), fechaIncorporacion.getMonth(),
				fechaIncorporacion.getDay());
		return (int) ChronoUnit.YEARS.between(fechaConvertida, LocalDate.now());
	}

	public boolean incorporadoAntes(int anio) {
		return fechaIncorporacion.getYear() < anio;
	}
}
