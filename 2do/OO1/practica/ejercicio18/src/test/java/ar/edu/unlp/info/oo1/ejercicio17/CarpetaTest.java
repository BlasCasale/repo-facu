package ar.edu.unlp.info.oo1.ejercicio17;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CarpetaTest {
	private Carpeta carpeta1;
	private Carpeta carpeta2;
	private Email email;
	private Email email2;
	private Email email3;
	private Email email4;
	private Archivo archivo;
	private EmailCategoriaPorTamaño categoriaPorTamaño;

	@BeforeEach
	void setUp() {
		carpeta1 = new Carpeta("inbox");
		carpeta2 = new Carpeta("junk");
		archivo = new Archivo(
				"El paradigma orientado a objetos permite resolver los problemas informáticos sin tener un fuerte acoplamiento y separando las responsabilidades mediante los principios SOLID.");
		email = new Email("Aprobado", "Usted aprobó la asignatura");
		email.add(archivo);
		email2 = new Email("Objetos",
				"Los objetos pueden componerse incorporando nuevas estructuras dentro para evitar acoplamiento.");
		email2.add(archivo);
		email3 = new Email("Java",
				"Lenguaje fuertemente tipado utilizado para aplicaciones con el requisito de alta seguridad.");
		email3.add(archivo);
		email3.add(archivo);
		email3.add(archivo);
		email3.add(archivo);
		email3.add(archivo);
		email3.add(archivo);
		email3.add(archivo);
		email3.add(archivo);
		email4 = new Email("Diagrama UML",
				"Metodo de modelacion de clases con sus atributos, metodos y sus relaciones con otras clases.");
		email4.add(archivo);
		email4.add(archivo);
		email4.add(archivo);
		email4.add(archivo);
		email4.add(archivo);
		email4.add(archivo);
		email4.add(archivo);
		email4.add(archivo);
		email4.add(archivo);
		categoriaPorTamaño = new EmailCategoriaPorTamaño();
	}

	void agregarEmail() {
		carpeta1.addEmail(email);
	}

	@Test
	void testAgregarEmail() {
		assertEquals(0, carpeta1.getCantidadEmails());
		agregarEmail();
		assertEquals(1, carpeta1.getCantidadEmails());
	}

	@Test
	void testRemoverMail() {
		agregarEmail();
		carpeta1.remove(email);
		assertEquals(0, carpeta1.getCantidadEmails());
	}

	@Test
	void testMoverEmail() {
		agregarEmail();
		assertNotNull(carpeta1.buscarEmail(email.getTitulo()));
		carpeta1.mover(email, carpeta2);
		assertNull(carpeta1.buscarEmail(email.getTitulo()));
		assertNotNull(carpeta2.buscarEmail(email.getTitulo()));
	}

	@Test
	void testBuscarEmail() {
		agregarEmail();
		assertNull(carpeta1.buscarEmail("Desaprobado"));
		assertNotNull(carpeta1.buscarEmail("Aprobado"));
	}

	@Test
	void testCalcularTamañoTotal() {
		assertEquals(0, carpeta1.calcularTamañoTotal());
		agregarEmail();
		assertEquals(208, carpeta1.calcularTamañoTotal());
	}

	@Test
	void testCantidadEmailPorCategoria() {
		carpeta1.addEmail(email);
		carpeta1.addEmail(email2);
		carpeta1.addEmail(email3);
		carpeta1.addEmail(email4);
		categoriaPorTamaño = carpeta1.cantidadMailPorCategoria();
		assertEquals(2, categoriaPorTamaño.getPequeño());
		assertEquals(0, categoriaPorTamaño.getMediano());
		assertEquals(2, categoriaPorTamaño.getGrande());
	}
}
