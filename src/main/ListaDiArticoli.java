package main;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/**
 * Definisce l' oggetto ListaDiArticoli che si occupa di mantenere
 * due liste di articoli, una lista della spesa e una di articoli cancellati.
 * Permette di aggiungere/rimuovere articoli da entrambe e ripristinarli da
 * quella dei cancellati a quella della spesa.
 * Implementa inoltre l'interfaccia Iterable cosi che si possa iterare sull'
 * oggetto con un costrutto for-each su entrambe le liste.
 * 
 * @author Robert Andrei Munteanu
 */
public class ListaDiArticoli implements Iterable<Articolo> {
	
	/**
	 * Variabile statica che viene usata nel caso venga creata una
	 * lista senza specificare un nome
	 */
	private static int numeroListeDefault = 1;
	
	private String nome;
	private List<Articolo> listaSpesa;
	private List<Articolo> listaCancellati;
	
	/**
	 * Costruttore di default che gestisce l'assenza di un nome
	 * utilizzando il contatore statico
	 */
	public ListaDiArticoli() {
		this(String.format("Lista %d", numeroListeDefault++));
	}
	
	/**
	 * Costruttore completo che inizializza il nome e crea le due liste
	 * 
	 * @param nome nome della lista 
	 */
	public ListaDiArticoli(String nome) {
		this.nome = nome;
		listaSpesa = new ArrayList<Articolo>();
		listaCancellati = new ArrayList<Articolo>();
	}
	
	
	/**
	 * Metodo che aggiunge un articolo alla lista della spesa
	 * soltanto se non esiste gia' in una delle due liste
	 * 
	 * @param a articolo da aggiungere
	 * @return ritorna 0 se l'operazione non va a successo e 1 se va a successo
	 */
	public int aggiungiArticolo(Articolo a) {
		if (listaSpesa.contains(a) || listaCancellati.contains(a)) return 0;
		listaSpesa.add(a);
		return 1;
	}
	
	/**
	 * Metodo che sposta un articolo dalla lista della spesa (se esiste)
	 * a quella dei cancellati
	 * 
	 * @param a articolo da rimuovere
	 * @return ritorna 0 se l'operazione non va a successo e 1 se va a successo
	 */
	public int rimuoviArticolo(Articolo a) {
		if (!listaSpesa.contains(a)) return 0;
		listaSpesa.remove(a);
		listaCancellati.add(a);
		return 1;
	}

	/**
	 * Metodo che sposta un articolo dalla lista dei cancellati (se esiste)
	 * a quella della spesa
	 * 
	 * @param a articolo da ripristinare
	 * @return ritorna 0 se l'operazione non va a successo e 1 se va a successo
	 */
	public int ripristinaArticolo(Articolo a) {
		if (!listaCancellati.contains(a)) return 0;
		listaCancellati.remove(a);
		listaSpesa.add(a);
		return 1;
	}
	
	/**
	 * Metodo che rimuove un articolo dalla lista dei cancellati se esiste
	 * 
	 * @param a articolo da rimuovere
	 * @return ritorna 0 se l'operazione non va a successo e 1 se va a successo
	 */
	public int eliminaArticolo(Articolo a) {
		if (!listaCancellati.contains(a)) return 0;
		listaCancellati.remove(a);
		return 1;
	}
	
	/**
	 * Metodo di utilita' per rimuovere tutti gli articoli dalla
	 * lista dei cancellati
	 */
	public void svuotaEliminati() {
		listaCancellati.clear();
	}
	
	
	public String getNome() {
		return nome;
	}

	public List<Articolo> getListaSpesa() {
		return listaSpesa;
	}
	
	public List<Articolo> getListaCancellati() {
		return listaCancellati;
	}
	
	/**
	 * Classe interna privata che viene usata per implementare un
	 * iteratore che itera su entrambe le liste, scelto per implementare
	 * un metodo di ricerca completa sull'oggetto
	 */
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
		
		/**
		 * Controlla se una delle due liste ha ancora valori da consumare
		 */
		@Override
		public boolean hasNext() {
			return itSpesa.hasNext() || itCancellati.hasNext();
		}
		
		/**
		 * Ritorna il prossimo articolo in listaSpesa+listaCancellati
		 */
		public Articolo next() {
			//itera prima sugli articoli salvati poi su quelli cancellati
			if (itSpesa.hasNext()) {
				return itSpesa.next();
			} else {
				return itCancellati.next();
			}
		}
	}
	
	/**
	 * @return ritorna un iteratore che itera su entrambe le liste
	 * come se fossero unite (non sono unite effettivamente per
	 * risparmiare memoria e evitare copie inutili)
	 */
	@Override
	public Iterator<Articolo> iterator() {
		return new ListaIterator();
	}
	
	/**
	 * Metodo di ricerca di tutti gli articoli in entrambe le liste con un prefisso
	 * @param prefix prefisso degli articoli da cercare
	 * @return ritorna una lista degli articoli con il prefisso prefix
	 */
	public List<Articolo> cercaArticolo(String prefix) {
		List<Articolo> result = new ArrayList<Articolo>();
		
		for (Articolo item : this) {
			if(item.getNota().startsWith(prefix)) result.add(item);
		}
		return result;
	}
	
	/**
	 * @return ritorna il prezzo totale degli articoli nella lista della spesa
	 */
	public double prezzoTotale() {
		double totale = 0.0;
		for(Articolo item: listaSpesa) {
			totale += item.getPrezzo();
		}
		return totale;
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(listaCancellati, listaSpesa, nome);
	}

	/**
	 * Si definisce che una lista di articoli e' uguale a un' altra se
	 * hanno gli stessi elementi in entrambe le liste e il nome non si considera
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ListaDiArticoli other = (ListaDiArticoli) obj;
		return Objects.equals(listaCancellati, other.listaCancellati) && Objects.equals(listaSpesa, other.listaSpesa);
	}
}
