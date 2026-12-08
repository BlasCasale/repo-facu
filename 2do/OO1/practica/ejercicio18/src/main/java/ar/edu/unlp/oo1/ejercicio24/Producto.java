package ar.edu.unlp.oo1.ejercicio24;

public class Producto {
	private String nombre;
	private String tipoMaterial;
	private double costo;
	private boolean esBiodegradable;

	public Producto(String unNombre, String unTipoMaterial, double unCosto, boolean unEsBiodegradable) {
		nombre = unNombre;
		tipoMaterial = unTipoMaterial;
		costo = unCosto;
		esBiodegradable = unEsBiodegradable;
	}
	
	public double getCosto() {
		return costo;
	}
}
