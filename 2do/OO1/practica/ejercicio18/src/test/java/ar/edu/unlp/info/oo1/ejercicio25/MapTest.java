package ar.edu.unlp.info.oo1.ejercicio25;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MapTest {
	private Map<Jugador, Integer> jugadores;

	@BeforeEach
	void setUp() {
		jugadores = new HashMap<Jugador, Integer>();
		jugadores.put(new Jugador("Lionel", "Messi"), 111);
		jugadores.put(new Jugador("Gabriel", "Batistuta"), 56);
		jugadores.put(new Jugador("Kun", "Agüero"), 42);
	}

	@Test
	void testEliminar() {
		assertNotNull(jugadores.remove(new Jugador("Kun", "Agüero")));
	}

	@Test
	void testActualizacion() {
		assertEquals(111, jugadores.get(new Jugador("Lionel", "Messi")));
		jugadores.put(new Jugador("Lionel", "Messi"), 112);
		assertEquals(112, jugadores.get(new Jugador("Lionel", "Messi")));
	}

	@Test
	void testNoDuplicados() {
		assertEquals(56, jugadores.putIfAbsent(new Jugador("Gabriel", "Batistuta"), 52));
	}

	@Test
	void testCantidadGoles() {
		int goles = jugadores.values().stream().mapToInt(Integer::intValue).sum();

		assertEquals(209, goles);
	}
}
