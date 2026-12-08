package ar.edu.unlp.info.oo1.ejercicio29;

public class CuentaDNI extends MetodoPago {
	private String sucursal;
	private double saldo;

	public CuentaDNI(String numero, String unaSucursal, double unSaldo) {
		super(numero);
		sucursal = unaSucursal;
		saldo = unSaldo;
	}

	@Override
	public boolean autorizarPago(double monto) {
		return saldo >= monto;
	}

	@Override
	public void pagar(double monto) {
		saldo -= monto;
		compras.add(new Compra(monto));
	}
}
