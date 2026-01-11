package main;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

/**
 * Definisce la clsse che si occupa della gestione delle ListaDiArticoli.
 * Ha una map statica che associa il nome della lista al riferimento del
 * suo oggetto, una lista static di categorie e una lista statica di articoli.
 * Permette la creazione di nuove liste, categorie e articoli e la loro
 * eliminazione
 * 
 * @author Robert Andrei Munteanu
 */
public class GestioneListe {

	private static Map<String, ListaDiArticoli> listeArticoli =
			new LinkedHashMap<String, ListaDiArticoli>(); 
	private static List<String> categorie = new ArrayList<String>();
	private static List<Articolo> articoli = new ArrayList<Articolo>();
	
	/**
	 * Impedisce l'istanziazione dato che la classe e' composta di
	 * elementi statici
	 */
	private GestioneListe() {}
	
	/**
	 * Crea una nuova lista e la aggiunge alla mappa nome-riferimento
	 * 
	 * @param nome nome della lista
	 * @throws IllegalArgumentException se esiste gia una lista con lo stesso nome
	 */
	public static void creaLista(String nome) {
		if (listeArticoli.get(nome) != null) 
			throw new IllegalArgumentException("Lista con questo nome gia presente");
		ListaDiArticoli l = new ListaDiArticoli(nome);
		listeArticoli.put(nome, l);
	}
	
	/**
	 * Crea una nuova lista e la aggiunge alla mappa nome-riferimento
	 * 
	 * @param l lista da aggiungere
	 * @throws IllegalArgumentException se esiste gia una lista con lo stesso nome
	 */
	public static void creaLista(ListaDiArticoli l) {
		if (listeArticoli.get(l.getNome()) != null) 
			throw new IllegalArgumentException("Lista con questo nome gia presente");
		listeArticoli.put(l.getNome(), l);
	}
	
	/**
	 * Elimina una lista dalla mappa se esiste
	 * 
	 * @param nome chiave della lista da rimuovere
	 */
	public static void eliminaLista(String nome) {
		if (listeArticoli.containsKey(nome))
			listeArticoli.remove(nome);
	}
	
	/**
	 * Aggiunge un articolo alla lista di articoli se non esiste
	 * inoltre aggiunge la sua categoria alla lista di categorie se non presente.
	 * Non solleva eccezioni se era presente prima
	 * 
	 * @param a articolo da aggiungere
	 */
	public static void creaArticolo(Articolo a) {
		if(!categorie.contains(a.getCategoria()))
			categorie.add(a.getCategoria());
		if(!articoli.contains(a))
			articoli.add(a);
	}
	
	/**
	 * Rimuove un articolo dalla lista di articoli se esiste
	 * non solleva eccezioni se non esiste
	 * 
	 * @param a articolo da rimuovere
	 */
	public static void rimuoviArticolo(Articolo a) {
		if (articoli.contains(a))
			articoli.remove(a);
	}
	
	/**
	 * Aggiunge una categoria alla lista di categorie se non esiste
	 * non solleva eccezioni se esisteva
	 * 
	 * @param cat categoria da aggiungere
	 */
	public static void creaCategoria(String cat) {
		if (!categorie.contains(cat))
			categorie.add(cat);
	}
	
	/**
	 * Rimuove una categoria alla lista di categorie se esiste
	 * non solleva eccezioni se non esiste
	 * 
	 * @param cat categoria da rimuovere
	 */
	public static void rimuoviCategoria(String cat) {
		if (categorie.contains(cat))
			categorie.remove(cat);
	}
	
	public static List<String> getCategorie() {
		return categorie;
	}
	
	public static List<Articolo> getArticoli() {
		return articoli;
	}
	
	public static Map<String, ListaDiArticoli> getListe() {
		return listeArticoli;
	}
}
