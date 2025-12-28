package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import main.Articolo;
import main.GestioneListe;

class ArticoloTest {

	@BeforeEach
	void reset() {
		GestioneListe.getCategorie().clear();
		GestioneListe.getArticoli().clear();
	}
	
	@Test
	void testCostruttoreCompleto() {
		
		assertEquals(0, GestioneListe.getArticoli().size());
		
		assertEquals(0, GestioneListe.getCategorie().size());
		assertFalse(GestioneListe.getCategorie().contains("Cibo"));
		
		Articolo a = new Articolo("Cibo", 15.4, "Pane");
		GestioneListe.creaArticolo(a);
		
		assertEquals(1, GestioneListe.getArticoli().size());
		assertTrue(GestioneListe.getArticoli().contains(a));
		
		assertEquals(1, GestioneListe.getCategorie().size());
		assertTrue(GestioneListe.getCategorie().contains("Cibo"));
		
		//controllo che non venga aggiunto se gia esiste
		GestioneListe.creaArticolo(new Articolo("Cibo", 15.4, "Pane"));
		assertEquals(1, GestioneListe.getArticoli().size());
		
		//controllo che venga creato l articolo ma non la categoria
		Articolo b = new Articolo("Cibo", 1.23, "Pane");
		GestioneListe.creaArticolo(b);
		
		assertEquals(2, GestioneListe.getArticoli().size());
		assertTrue(GestioneListe.getArticoli().contains(b));
		
		assertEquals(1, GestioneListe.getCategorie().size());
		
		Articolo c = new Articolo("Bevanda", 1.0, "Acqua");
		GestioneListe.creaArticolo(c);
		
		assertEquals(3, GestioneListe.getArticoli().size());
		assertTrue(GestioneListe.getArticoli().contains(c));
		
		assertEquals(2, GestioneListe.getCategorie().size());
	}

	@Test
	void testCostruttoreVuoto() {
		
		assertEquals(0, GestioneListe.getArticoli().size());
		
		assertEquals(0, GestioneListe.getCategorie().size());
		assertFalse(GestioneListe.getCategorie().contains("Cibo"));
		
		Articolo a = new Articolo();
		GestioneListe.creaArticolo(a);
		
		assertEquals(1, GestioneListe.getArticoli().size());
		assertTrue(GestioneListe.getArticoli().contains(a));
		assertEquals(0.0, GestioneListe.getArticoli()
				.get(GestioneListe.getArticoli()
						.indexOf(a)).getPrezzo());
		
		assertEquals(1, GestioneListe.getCategorie().size());
		assertTrue(GestioneListe.getCategorie().contains("Non categorizzato"));
		
		assertTrue(ricercaArticolo(""));
		
		//controllo che non venga creato un altro articolo vuoto/default se gia presente
		Articolo b = new Articolo();
		GestioneListe.creaArticolo(b);
		
		assertEquals(1, GestioneListe.getCategorie().size());
		assertEquals(1, GestioneListe.getArticoli().size());
	}
	
	@Test
	void testCostruttoriParziali() {
		
		assertEquals(0, GestioneListe.getArticoli().size());
		
		assertEquals(0, GestioneListe.getCategorie().size());
		assertFalse(GestioneListe.getCategorie().contains("Cibo"));
		
		//costruttore solo nota
		Articolo a = new Articolo("Pane");
		GestioneListe.creaArticolo(a);
		
		assertEquals(1, GestioneListe.getArticoli().size());
		assertTrue(GestioneListe.getArticoli().contains(a));
		assertTrue(ricercaArticolo("Pane"));
		
		assertEquals(1, GestioneListe.getCategorie().size());
		assertTrue(GestioneListe.getCategorie().contains("Non categorizzato"));
		
		Articolo b = new Articolo("Pesce");
		GestioneListe.creaArticolo(b);
		
		//controllo prezzo di default e che rimanga sempre solo una categoria default
		assertEquals(2, GestioneListe.getArticoli().size());
		assertTrue(GestioneListe.getArticoli().contains(b));
		assertTrue(ricercaArticolo("Pesce"));
		assertEquals(0.0, GestioneListe.getArticoli()
				.get(GestioneListe.getArticoli()
						.indexOf(b)).getPrezzo());
		
		assertEquals(1, GestioneListe.getCategorie().size());
		assertTrue(GestioneListe.getCategorie().contains("Non categorizzato"));
		
		//costruttore prezzo,nota
		Articolo c = new Articolo(10, "Miele");
		GestioneListe.creaArticolo(c);
		
		assertEquals(3, GestioneListe.getArticoli().size());
		assertTrue(GestioneListe.getArticoli().contains(c));
		assertTrue(ricercaArticolo("Miele"));
		assertEquals(10, GestioneListe.getArticoli()
				.get(GestioneListe.getArticoli()
						.indexOf(c)).getPrezzo());
		
		assertEquals(1, GestioneListe.getCategorie().size());
		assertTrue(GestioneListe.getCategorie().contains("Non categorizzato"));
	}
	
	boolean ricercaArticolo(String nota) {
		for(Articolo item: GestioneListe.getArticoli()) {
			if (item.getNota().equals(nota)) return true;
		}
		return false;
	}
	
}
