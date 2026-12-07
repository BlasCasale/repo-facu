package ar.edu.unlp.oo1.ejercicio24;

public class Tecnico {
	private String nombreCompleto;
	private String especialidad;
	private double valorHora;

	public Tecnico(String unNombreCompleto, String unaEspecialidad, double unValorHora) {
		nombreCompleto = unNombreCompleto;
		especialidad = unaEspecialidad;
		valorHora = unValorHora;
	}

	public double getValorHora() {
		return valorHora;
	}
}
