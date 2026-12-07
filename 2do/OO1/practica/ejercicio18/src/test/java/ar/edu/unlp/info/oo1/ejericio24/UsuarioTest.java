package ar.edu.unlp.info.oo1.ejericio24;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ar.edu.unlp.oo1.ejercicio24.OrdenCompra;
import ar.edu.unlp.oo1.ejercicio24.OrdenServicio;
import ar.edu.unlp.oo1.ejercicio24.Producto;
import ar.edu.unlp.oo1.ejercicio24.Tecnico;
import ar.edu.unlp.oo1.ejercicio24.Usuario;

public class UsuarioTest {
	private Producto panelSolar;
	private Producto compostera;
	private Producto calefonSolar;
	private OrdenCompra ordenCompra;
	private OrdenServicio ordenServicio;
	private Tecnico tecnica;
	private Usuario usuario;

	@BeforeEach
	void setUp() {
		usuario = new Usuario("Juan Martinez", "calle falsa");
		ordenCompra = new OrdenCompra(LocalDate.now(), usuario.getDomicilio(), 0);
		panelSolar = new Producto("panel solar", "aluminio", 35000, true);
		compostera = new Producto("compostera", "madera", 8000, true);
		calefonSolar = new Producto("calefon solar", "aluminio", 50000, true);
		ordenServicio = new OrdenServicio(LocalDate.now(), usuario.getDomicilio(), "colocacion de panel solar", 5);
		tecnica = new Tecnico("Lucia Iraola", "Instalaciones solares", 4500);
	}

	@Test
	void testCalcularCostoOrdenCompra() {
		ordenCompra.addProducto(compostera);
		ordenCompra.addProducto(panelSolar);
		assertEquals(43000, ordenCompra.calcularCosto());
		ordenCompra.addProducto(calefonSolar);
		ordenCompra.addProducto(calefonSolar);
		ordenCompra.addProducto(calefonSolar);
		assertEquals(173700, ordenCompra.calcularCosto());
	}

	@Test
	void testCalcularCostoOrdenServicio() {
		ordenServicio.addTecnico(tecnica);
		ordenCompra.addProducto(calefonSolar);
		usuario.agregarOrden(ordenCompra);
		usuario.agregarOrden(ordenServicio);
		assertEquals(72500, ordenCompra.calcularCosto() + ordenServicio.calcularCosto());

		ordenServicio.addTecnico(tecnica);
		ordenServicio.addTecnico(tecnica);
		ordenServicio.addTecnico(tecnica);
		ordenServicio.addTecnico(tecnica);
		assertEquals(101250, ordenServicio.calcularCosto());
	}

}
