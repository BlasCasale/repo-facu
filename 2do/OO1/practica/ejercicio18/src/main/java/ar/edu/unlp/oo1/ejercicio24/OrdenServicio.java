package ar.edu.unlp.oo1.ejercicio24;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrdenServicio extends Orden {
	private String descripcion;
	private int horas;
	private List<Tecnico> tecnicos;

	public OrdenServicio(LocalDate fecha, String domicilio, String unaDescripcion, int unasHoras) {
		super(fecha, domicilio);
		descripcion = unaDescripcion;
		horas = unasHoras;
		tecnicos = new ArrayList<Tecnico>();
	}

	@Override
	public double calcularCosto() {
		double costoTotal = horas * tecnicos.stream().mapToDouble(Tecnico::getValorHora).sum();
		return tecnicos.size() >= 5 ? costoTotal * 0.9 : costoTotal;
	}

	public void addTecnico(Tecnico tec) {
		tecnicos.add(tec);
	}
}
