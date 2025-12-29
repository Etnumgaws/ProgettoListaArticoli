package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import main.Articolo;
import main.GestioneListe;
import main.ListaDiArticoli;

class ListaDiArticoliTest {

	@BeforeEach
	void reset() {
		ListaDiArticoli.numeroListeDefault = 1;
		GestioneListe.getListe().clear();
	}
	
	@Test
	void testCostruttoreVuoto() {
		
		assertEquals(0, GestioneListe.getListe().size());
		
		ListaDiArticoli l1 = new ListaDiArticoli();
		GestioneListe.creaLista(l1);
		
		assertEquals(1, GestioneListe.getListe().size());
		assertTrue(l1.getNome().equals("lista 1"));
		
		ListaDiArticoli l2 = new ListaDiArticoli();
		GestioneListe.creaLista(l2);
		
		assertEquals(2, GestioneListe.getListe().size());
		assertTrue(l2.getNome().equals("lista 2"));
		
		//controllo che le liste siano inizializzate
		assertFalse(l2.getListaSpesa() == null);
		assertTrue(l2.getListaCancellati() != null);
	}
	
	@Test
	void testCostruttoreCompleto() {

		assertEquals(0, GestioneListe.getListe().size());
		
		ListaDiArticoli l1 = new ListaDiArticoli("Lista dei desideri");
		GestioneListe.creaLista(l1);
		
		assertEquals(1, GestioneListe.getListe().size());
		assertTrue(l1.getNome().equals("Lista dei desideri"));
		
		assertFalse(l1.getListaSpesa() == null);
		assertTrue(l1.getListaCancellati() != null);
	}
	
	@Test
	void testAggiuntaArticolo() {
		
		Articolo a = new Articolo("Cibo", 1, "Pane");
		ListaDiArticoli l = new ListaDiArticoli();
		
		GestioneListe.creaArticolo(a);
		GestioneListe.creaLista(l);
		
		assertEquals(1, l.aggiungiArticolo(a));
		assertEquals(1, l.getListaSpesa().size());
		
		//controllo che non sia aggiunto se gia presente
		assertEquals(0, l.aggiungiArticolo(a));
		assertEquals(1, l.getListaSpesa().size());
		
	}
	
	@Test
	void testRimozioneArticolo() {
		
		Articolo a = new Articolo("Cibo", 1, "Pane");
		Articolo b = new Articolo("Cibo", 2, "Carne");
		
		ListaDiArticoli l = new ListaDiArticoli();
		assertEquals(0, l.getListaCancellati().size());
		
		GestioneListe.creaArticolo(a);
		GestioneListe.creaLista(l);
		
		assertEquals(1, l.aggiungiArticolo(a));
		assertEquals(1, l.aggiungiArticolo(b));
		assertEquals(2, l.getListaSpesa().size());
		
		assertEquals(1, l.rimuoviArticolo(a));
		assertEquals(1, l.getListaSpesa().size());
		assertEquals(1, l.getListaCancellati().size());
		
		//rimozione articolo non presente in listaSpesa
		assertEquals(0, l.rimuoviArticolo(a)); //non genera eccezioni ma ritorna 0 invece di 1
	}
	
	@Test
	void testAggiuntaArticoloCancellato() {
		
		Articolo a = new Articolo("Cibo", 1, "Pane");
		ListaDiArticoli l = new ListaDiArticoli();
		assertEquals(0, l.getListaCancellati().size());
		
		GestioneListe.creaArticolo(a);
		GestioneListe.creaLista(l);
		
		assertEquals(1, l.aggiungiArticolo(a));
		//si sposta nella lista dei cancellati
		assertEquals(1, l.rimuoviArticolo(a));
		assertEquals(1, l.getListaCancellati().size());
		
		//controllo che non sia aggiunto se gia presente nella lista spesa o cancellati
		assertEquals(0, l.aggiungiArticolo(a));
		assertEquals(0, l.getListaSpesa().size());
	}

	@Test
	void testRipristinoArticoloCancellato() {
		
		Articolo a = new Articolo("Cibo", 1, "Pane");
		ListaDiArticoli l = new ListaDiArticoli();
		assertEquals(0, l.getListaCancellati().size());
		
		GestioneListe.creaArticolo(a);
		GestioneListe.creaLista(l);
		
		assertEquals(1, l.aggiungiArticolo(a));
		assertEquals(1, l.rimuoviArticolo(a));
		assertEquals(1, l.getListaCancellati().size());
		assertEquals(0, l.getListaSpesa().size());
		
		assertEquals(1, l.ripristinaArticolo(a));
		assertEquals(0, l.getListaCancellati().size());
		assertEquals(1, l.getListaSpesa().size());
		
		//controllo se e' gestito il caso dove non e' presente in lista cancellati
		assertEquals(0, l.ripristinaArticolo(a));
	}
	
	@Test
	void testEliminaArticolo() {
		
		Articolo a = new Articolo("Cibo", 1, "Pane");
		ListaDiArticoli l = new ListaDiArticoli();
		assertEquals(0, l.getListaCancellati().size());
		
		GestioneListe.creaArticolo(a);
		GestioneListe.creaLista(l);
		
		assertEquals(1, l.aggiungiArticolo(a));
		assertEquals(1, l.rimuoviArticolo(a));
		assertEquals(1, l.getListaCancellati().size());
		assertEquals(0, l.getListaSpesa().size());
		
		assertEquals(1, l.eliminaArticolo(a));
		assertEquals(0, l.getListaSpesa().size());
		assertEquals(0, l.getListaCancellati().size());
		
		//controllo se e' gestito il caso dove non e' presente in lista cancellati
		assertEquals(0, l.eliminaArticolo(a));
	}
	
	@Test
	void testSvuotaEliminati() {
		
		Articolo a = new Articolo("Cibo", 1, "Pane");
		Articolo b = new Articolo("Cibo", 2, "Carne");
		
		ListaDiArticoli l = new ListaDiArticoli();
		assertEquals(0, l.getListaCancellati().size());
		
		GestioneListe.creaArticolo(a);
		GestioneListe.creaLista(l);
		
		assertEquals(1, l.aggiungiArticolo(a));
		assertEquals(1, l.aggiungiArticolo(b));
		assertEquals(2, l.getListaSpesa().size());
		
		assertEquals(1, l.rimuoviArticolo(a));
		assertEquals(1, l.rimuoviArticolo(b));
		assertEquals(0, l.getListaSpesa().size());
		assertEquals(2, l.getListaCancellati().size());
		
		l.svuotaEliminati();
		
		assertEquals(0, l.getListaCancellati().size());
	}
	
	@Test
	void testCercaArticolo() {
		
		Articolo a = new Articolo("Cibo", 1, "Pane");
		ListaDiArticoli l = new ListaDiArticoli();
		assertEquals(0, l.getListaCancellati().size());
		
		GestioneListe.creaArticolo(a);
		GestioneListe.creaLista(l);
		
		assertEquals(1, l.aggiungiArticolo(a));
		
		assertEquals(1, l.cercaArticolo("P").size());
		assertEquals(1, l.cercaArticolo("Pa").size());
		assertEquals(0, l.cercaArticolo("G").size());
		
		Articolo b = new Articolo("Bevanda", 2, "Peroni");
		
		assertEquals(1, l.aggiungiArticolo(b));
		
		assertEquals(2, l.cercaArticolo("P").size());
		assertEquals(1, l.cercaArticolo("Pa").size());
		assertEquals(0, l.cercaArticolo("G").size());
		
	}
	
	@Test
	void testTotale() {
		
		Articolo a = new Articolo("Cibo", 1, "Pane");
		Articolo b = new Articolo("Cibo", 2.1, "Carne");
		
		ListaDiArticoli l = new ListaDiArticoli();
		assertEquals(0, l.getListaCancellati().size());
		
		GestioneListe.creaArticolo(a);
		GestioneListe.creaArticolo(b);
		GestioneListe.creaLista(l);
		
		assertEquals(1, l.aggiungiArticolo(a));
		assertEquals(1, l.aggiungiArticolo(b));
		assertEquals(2, l.getListaSpesa().size());
		
		assertEquals(3.1, l.prezzoTotale());
		
	}
	
	@Test
	void testEquals() {
		
		Articolo a = new Articolo("Cibo", 1, "Pane");
		Articolo b = new Articolo("Cibo", 2.1, "Carne");
		
		ListaDiArticoli l = new ListaDiArticoli();
		ListaDiArticoli l2 = new ListaDiArticoli();
		assertEquals(0, l.getListaCancellati().size());
		
		GestioneListe.creaArticolo(a);
		GestioneListe.creaArticolo(b);
		GestioneListe.creaLista(l);
		GestioneListe.creaLista(l2);
		
		l.aggiungiArticolo(a);
		l2.aggiungiArticolo(a);
		
		assertTrue(l.equals(l2));
		assertFalse(l.equals(""));
		assertFalse(l.equals(null));
		
		l2.aggiungiArticolo(b);
		
		assertFalse(l.equals(l2));
		
		l.aggiungiArticolo(b);
		
		assertTrue(l.equals(l2));
	}
}
