package main;

import java.util.ArrayList;
import java.util.List;

/**
 * Definisce l' oggetto ListaDiArticoli che si occupa di mantenere
 * due liste di articoli, una lista della spesa e una di articoli cancellati.
 * Permette di aggiungere/rimuovere articoli da entrambe e ripristinarli da
 * quella dei cancellati a quella della spesa.
 * 
 * @author Robert Andrei Munteanu
 */
public class ListaDiArticoli { //TODO:implements Iterable setter/getter, toString e equals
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
	
	public String getNome() {
		return nome;
	}
}
