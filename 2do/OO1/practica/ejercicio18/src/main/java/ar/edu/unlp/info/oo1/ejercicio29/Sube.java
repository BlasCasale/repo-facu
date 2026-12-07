package ar.edu.unlp.info.oo1.ejercicio29;

public class Sube {
	private double saldo;

	public Sube() {
		saldo = 0;
	}

	public boolean autorizarPago(double monto) {
		return saldo >= monto;
	}

	public void pagar(double monto) {
		if (autorizarPago(monto)) {
			saldo -= monto;
		}
	}

	public boolean recargar(double monto, MetodoPago metodoPago) {

		if (metodoPago.autorizarPago(monto)) {
			saldo += monto;
			metodoPago.pagar(monto);
			return true;
		}

		return false;
	}
}
