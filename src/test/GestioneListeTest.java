package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import main.GestioneListe;
import main.ListaDiArticoli;

class GestioneListeTest {

	@BeforeEach
	void reset() {
		GestioneListe.getCategorie().clear();
		GestioneListe.getArticoli().clear();
		GestioneListe.getListe().clear();
	}
	
	@Test
	void testSetup() {
		
		//GestioneListe gl = new GestioneListe(); //not visible come previsto
		
		assertEquals(0, GestioneListe.getArticoli().size());
		assertEquals(0, GestioneListe.getCategorie().size());
		assertEquals(0, GestioneListe.getListe().size());
	}
	
	@Test
	void testCreaLista() {
		
		assertEquals(0, GestioneListe.getListe().size());
		assertTrue(GestioneListe.getListe().get("Lista dei desideri") == null);
		
		GestioneListe.creaLista("Lista dei desideri");
		
		assertEquals(1, GestioneListe.getListe().size());
		assertTrue(GestioneListe.getListe().get("Lista dei desideri") != null);
		
		ListaDiArticoli l = new ListaDiArticoli("Lista della spesa");
		GestioneListe.creaLista(l);
		
		assertEquals(2, GestioneListe.getListe().size());
		assertTrue(GestioneListe.getListe().get("Lista della spesa") != null);
		
		assertThrows(IllegalArgumentException.class,
				() -> GestioneListe.creaLista("Lista della spesa"));
	}
	
	@Test
	void testEliminaLista() {
		
		assertEquals(0, GestioneListe.getListe().size());
		assertTrue(GestioneListe.getListe().get("Lista dei desideri") == null);
		
		GestioneListe.creaLista("Lista dei desideri");
		assertEquals(1, GestioneListe.getListe().size());
		
		GestioneListe.eliminaLista("Li");
		assertEquals(1, GestioneListe.getListe().size());
		
		GestioneListe.eliminaLista("Lista dei desideri");
		assertEquals(0, GestioneListe.getListe().size());
	}

}
