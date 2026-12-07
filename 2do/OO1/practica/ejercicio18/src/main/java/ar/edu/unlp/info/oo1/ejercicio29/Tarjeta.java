package ar.edu.unlp.info.oo1.ejercicio29;

import java.util.Date;

public class Tarjeta extends MetodoPago {
	private String titular;
	private Date vencimiento;

	public Tarjeta(String numero, String unTitular, Date unVencimiento) {
		super(numero);
		titular = unTitular;
		vencimiento = unVencimiento;
	}

	@Override
	public boolean autorizarPago(double monto) {
		return true;
	}

	@Override
	public void pagar(double monto) {
		compras.add(new Compra(monto));
	}
}
