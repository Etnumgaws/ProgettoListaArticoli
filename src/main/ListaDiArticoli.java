package main;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Definisce l' oggetto ListaDiArticoli che si occupa di mantenere
 * due liste di articoli, una lista della spesa e una di articoli cancellati.
 * Permette di aggiungere/rimuovere articoli da entrambe e ripristinarli da
 * quella dei cancellati a quella della spesa.
 * 
 * @author Robert Andrei Munteanu
 */
public class ListaDiArticoli implements Iterable<Articolo>{ //TODO:setter/getter, toString e equals
	//TODO: scrivere javadoc metodi mancanti
	private static int numeroListeDefault = 1;
	
	private String nome;
	private List<Articolo> listaSpesa;
	private List<Articolo> listaCancellati;
	
	/**
	 * Costruttore di default che gestisce l'assenza di un nome
	 * utilizzando un contatore statico
	 */
	public ListaDiArticoli() {
		this(String.format("lista %d", numeroListeDefault++));
	}
	
	/**
	 * Costruttore completo che inizializza il nome e crea le due liste
	 * 
	 * @param nome Indica il nome della lista 
	 */
	public ListaDiArticoli(String nome) {
		this.nome = nome;
		listaSpesa = new ArrayList<Articolo>();
		listaCancellati = new ArrayList<Articolo>();
	}
	
	//gestire eccezioni
	
	//TODO: controllare che non sia gia presente
	public int aggiungiArticolo(Articolo a) {
		listaSpesa.add(a);
		return 1;
	}
	
	public int rimuoviArticolo(Articolo a) {
		listaSpesa.remove(a);
		listaCancellati.add(a);
		return 1;
	}

	public int ripristinaArticolo(Articolo a) {
		listaCancellati.remove(a);
		listaSpesa.add(a);
		return 1;
	}
	
	//TODO: controllare che esista
	public int eliminaArticolo(Articolo a) {
		listaCancellati.remove(a);
		return 1;
	}
	
	public int svuotaEliminati() {
		listaCancellati.clear();
		return 1;
	}
	
	
	public String getNome() {
		return nome;
	}
	
	
	//TODO: valutare se usare un iterator solo per listaSpesa e un altro completo
	// (lista spesa e' quello che implementa iterator()
	// l altro viene usato privatamente in cercaArticolo
	private class ListaIterator implements Iterator<Articolo>{
		
		private Iterator<Articolo> itSpesa = listaSpesa.iterator();
		private Iterator<Articolo> itCancellati = listaCancellati.iterator();
		
// inizialmente avevo usato questa versione ma creava una copia non
// necessaria delle liste
		
//		private ArrayList<Articolo> listaTotale = new ArrayList<Articolo>();
//		
//		{
//			listaTotale.addAll(listaSpesa);
//			listaTotale.addAll(listaCancellati);
//		}
		
		
		@Override
		public boolean hasNext() {
			return itSpesa.hasNext() || itCancellati.hasNext();
		}
		
		public Articolo next() {
			//itera prima sugli articoli salvati poi su quelli cancellati
			if (itSpesa.hasNext()) {
				return itSpesa.next();
			} else {
				return itCancellati.next();
			}
		}
	}
	
	@Override
	public Iterator<Articolo> iterator() {
		return new ListaIterator();
	}
	
	public boolean cercaArticolo(String prefix) {
		for (Articolo item : this) {
			if(item.getNota().startsWith(prefix)) return true;
		}
		return false;
	}
	
	public float prezzoTotale() {
		float totale = 0.0f;
		for(Articolo item: listaSpesa) {
			totale += item.getPrezzo();
		}
		return totale;
	}
}
