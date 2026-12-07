package ar.edu.unlp.oo1.ejercicio24;

import java.time.LocalDate;

public class OrdenCompra extends Orden {
	private double precioEnvio;

	public OrdenCompra(LocalDate fecha, String domicilio, double unPrecioEnvio) {
		super(fecha, domicilio);
		precioEnvio = unPrecioEnvio;
	}

	@Override
	public double calcularCosto() {
		double costoTotal = precioEnvio + productos.stream().mapToDouble(Producto::getCosto).sum();
		return productos.size() >= 5 ? costoTotal * 0.9 : costoTotal;
	}

	public void addProducto(Producto prod) {
		productos.add(prod);
	}
}
