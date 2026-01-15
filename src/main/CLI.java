package main;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import jbook.util.Input;

/**
 * Classe per l'interfaccia a linea di comando.
 * 
 * @author Robert Andrei Munteanu
 */
public class CLI {

	/**
	 * Mappa per associare un id a un oggetto ListaDiArticoli usata internamente
	 */
	private static Map<Integer, ListaDiArticoli> idMap = new LinkedHashMap<Integer, ListaDiArticoli>();
	/**
	 * Mappa per associare un id a un oggetto Articolo usata internamente
	 */
	private static Map<Integer, Articolo> articoliIdMap = new LinkedHashMap<Integer, Articolo>();

	/**
	 * Metodo per avviare l'interfaccia
	 */
	public static void avvia() {
		while (true) {
			mostraListe();
		}
	}

	/**
	 * Stampa tutte le liste in GestioneListe e mostra le operazioni possibili
	 * Resetta la map e riassocia i numeri alle mappe 
	 * Loop di selezione operazione via numero in riga di comando
	 */
	private static void mostraListe() {

		idMap.clear();
		System.out.println("Le tue liste\n");
		System.out.println("0 + Aggiungi nuova lista");
		int i = 1;
		for (ListaDiArticoli lista : GestioneListe.getListe().values()) {
			idMap.put(i, lista);
			System.out.println(i++ + " - " + lista.getNome());
		}
		System.out.println("\n Premi INVIO per chiudere o inserisci" + " numero per visualizzare lista\n");

		boolean flag = true;
		while (flag) {
			String scelta = Input.readString();
			// chiudi app
			if (scelta == "") {
				flag = false;
				System.out.println("Arrivederci");
				System.exit(0);
			}

			try {
				if (Integer.parseInt(scelta) == 0) {
					flag = false;
					creaLista();
				} else {
					if (Integer.parseInt(scelta) > 0 && Integer.parseInt(scelta) < i) {
						flag = false;
						apriLista(Integer.parseInt(scelta));
					} else {
						System.out.println("Inserire un numero da 0 a " + (i-1) + " o premere INVIO");
					}
				}

			} catch (NumberFormatException e) {
				System.out.println("Inserire un numero da 0 a " + i + " o premere INVIO");
			}
		}
	}

	/**
	 * Chiede in input il nome da inserire e costruisce la lista
	 */
	private static void creaLista() {

		while(true) {
			System.out.println("Inserisci il nome della lista o premi INVIO per un nome" + " di default");
			try {
				String nome = Input.readString();
				if (nome.equals("")) {
					GestioneListe.creaLista(new ListaDiArticoli());
					System.out.println("Lista creata");
					return;
				}
				else {
					GestioneListe.creaLista(nome);
					System.out.println("Lista creata");
					return;
				}
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		}
	}

	/**
	 * Visualizza articoli di una lista
	 * @param id id della lista nella mappa
	 */
	private static void apriLista(int id) {

		while (true) {
			articoliIdMap.clear();

			ListaDiArticoli lista = idMap.get(id);

			System.out.println(lista.getNome() + "\n");
			System.out.println("- - Elimina lista");
			System.out.println("0 + Aggiungi articolo");

			int i = 1;
			for (Articolo a : lista.getListaSpesa()) {
				articoliIdMap.put(i, a);
				System.out.println(i++ + " - " + a.toString());
			}
			
			System.out.println("\nEliminati\n");

			for (Articolo a : lista.getListaCancellati()) {
				articoliIdMap.put(i, a);
				System.out.println(i++ + " - " + a.toString());
			}

			System.out.println("\n Premi INVIO per tornare indietro o inserisci" + " numero per modificare articolo\n");

			boolean flag = true;
			while (flag) {
				String scelta = Input.readString();
				if (scelta.equals("")) {
					flag = false;
					return;
				}
				
				if (scelta.equals("-")) {
					flag = false;
					GestioneListe.eliminaLista(lista.getNome());
					return;
				}

				try {
					if (Integer.parseInt(scelta) == 0) {
						flag = false;
						creaArticolo(lista);
					} else {
						if (Integer.parseInt(scelta) > 0 && Integer.parseInt(scelta) < i) {
							flag = false;
							modificaArticolo(id, Integer.parseInt(scelta));
						} else {
							System.out.println("Inserire un numero da 0 a " + (i-1) + " o premere INVIO");
						}
					}

				} catch (NumberFormatException e) {
					System.out.println(
							"Inserire un numero da 0 a " + GestioneListe.getListe().size() + " o premere INVIO");
				}
			}
		}

	}

	
	/**
	 * Crea un articolo e lo aggiunge alla lista
	 * @param lista lista in cui viene aggiunto il nuovo articolo
	 */
	private static void creaArticolo(ListaDiArticoli lista) {

		boolean flag = true;
		String nota = "", categoria = "";
		double prezzo = 0;

		while (flag) {
			System.out.println("Inserisci nome articolo: ");
			nota = Input.readString();

			if (!nota.equals("")) {
				flag = false;
			} else {
				System.out.println("Nome non valido");
			}
		}

		flag = true;

		while (flag) {
			System.out.println("Inserisci prezzo articolo: ");
			try {
				String prezzoS = Input.readString();

				if (prezzoS.equals(""))
					prezzo = Articolo.DEFAULT_PREZZO;
				else
					prezzo = Double.parseDouble(prezzoS);

				flag = false;
			} catch (NumberFormatException e) {
				System.out.println("Prezzo non valido");
			}
		}

		flag = true;

		while (flag) {
			System.out.println("Inserisci categoria articolo: ");
			categoria = Input.readString();

			if (categoria.equals(""))
				categoria = Articolo.DEFAULT_CATEGORIA;
			flag = false;
		}

		Articolo a = new Articolo(categoria, prezzo, nota);
		GestioneListe.creaArticolo(a);
		lista.aggiungiArticolo(a);

	}

	/**
	 * Permette di scegliere operazioni di modifica su un articolo
	 * @param listaId id della lista in cui si trova l'articolo
	 * @param id id dell'articolo da modificare
	 */
	private static void modificaArticolo(int listaId, int id) {

		boolean flagEliminato = false;
		System.out.println("Che operazione vuoi svolgere sull' articolo?\n");

		System.out.println("1 - Cambio Nome");
		System.out.println("2 - Cambio Prezzo");
		System.out.println("3 - Cambio Categoria");

		if (idMap.get(listaId).getListaCancellati().contains(articoliIdMap.get(id))) {
			flagEliminato = true;
			System.out.println("4 - Ripristina");
			System.out.println("5 - Elimina definitivamente");
		} else {
			System.out.println("4 - Elimina");
		}

		System.out.println(
				"\n Premi INVIO per tornare indietro o inserisci" + " numero per modificare lo stato dell' articolo\n");

		while (true) {
			String scelta = Input.readString();
			if (scelta.equals("")) {
				return;
			}

			try {
				switch(Integer.parseInt(scelta)) {
				case 1:
					cambiaNome(listaId, id, flagEliminato);
					return;
				case 2:
					cambiaPrezzo(listaId, id, flagEliminato);
					return;
				case 3:
					cambiaCategoria(listaId, id, flagEliminato);
					return;
				default:
				}
				
				if (Integer.parseInt(scelta) == 4 && flagEliminato) {
					ripristina(listaId, id);
					return;
				} else if (Integer.parseInt(scelta) == 5 && flagEliminato) {
					eliminaDefinitivamente(listaId, id);
					return;
				} else if (Integer.parseInt(scelta) == 4 && !flagEliminato) {
					elimina(listaId, id);
					return;
				} else {
					System.out.println("Inserire numero corretto");
				}

			} catch (NumberFormatException e) {
				System.out.println("Inserire numero corretto");
			}
		}
	}

	
	private static void elimina(int listaId, int id) {
		idMap.get(listaId).rimuoviArticolo(articoliIdMap.get(id));
	}
	private static void ripristina(int listaId, int id) {
		idMap.get(listaId).ripristinaArticolo(articoliIdMap.get(id));
	}
	private static void eliminaDefinitivamente(int listaId, int id) {
		idMap.get(listaId).eliminaArticolo(articoliIdMap.get(id));
	}
	
	private static void cambiaNome(int listaId, int id, boolean eliminato) {
		
		ListaDiArticoli lista = idMap.get(listaId);
		List<Articolo> listaSpesa = lista.getListaSpesa();
		List<Articolo> listaCancellati = lista.getListaCancellati();
		
		while(true) {
			String nuovoNome = Input.readString("Inserisci nuovo nome\n");
			if (nuovoNome.equals("")) System.out.println("Nome non valido");
			else if (!eliminato) {
				listaSpesa.get(listaSpesa.indexOf(articoliIdMap.get(id))).setNota(nuovoNome);
				return;

			} else {
				listaCancellati.get(listaCancellati.indexOf(articoliIdMap.get(id))).setNota(nuovoNome);
				return;
			}
		}
	}
	private static void cambiaPrezzo(int listaId, int id, boolean eliminato) {
		
		ListaDiArticoli lista = idMap.get(listaId);
		List<Articolo> listaSpesa = lista.getListaSpesa();
		List<Articolo> listaCancellati = lista.getListaCancellati();
		
		while(true) {
			try {
				double nuovoPrezzo = Input.readDouble("Inserisci nuovo prezzo\n");
				if (!eliminato) {
					listaSpesa.get(listaSpesa.indexOf(articoliIdMap.get(id))).setPrezzo(nuovoPrezzo);
					return;
				} else {
					listaCancellati.get(listaCancellati.indexOf(articoliIdMap.get(id))).setPrezzo(nuovoPrezzo);
					return;
				}
			} catch (NumberFormatException e) {
				System.out.println("Inserire numero");
			}
		}
	}
	private static void cambiaCategoria(int listaId, int id, boolean eliminato) {
		
		ListaDiArticoli lista = idMap.get(listaId);
		List<Articolo> listaSpesa = lista.getListaSpesa();
		List<Articolo> listaCancellati = lista.getListaCancellati();
		
		String nuovaCategoria = Input.readString("Inserisci nuova categoria\n");
		if (nuovaCategoria.equals("")) listaSpesa.get(listaSpesa.indexOf(articoliIdMap.get(id))).setCategoria(Articolo.DEFAULT_CATEGORIA);
		else if (!eliminato) {
			listaSpesa.get(listaSpesa.indexOf(articoliIdMap.get(id))).setCategoria(nuovaCategoria);
		} else {
			listaCancellati.get(listaCancellati.indexOf(articoliIdMap.get(id))).setCategoria(nuovaCategoria);
		}
	}
}
