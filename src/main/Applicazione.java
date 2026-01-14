package main;

import gui.GUI;
import jbook.util.Input;

/**
 * Classe main da cui parte l'applicazione.
 * Viene usata per scegliere quale tipo di interfaccia
 * usare e per avviarla
 */
public class Applicazione {

	/**
	 * Fa scegliere all'utente quale interfaccia usare e la avvia
	 */
	public static void main(String[] args) {
		
		while (true) {
			System.out.println("Vuoi usare l' interfaccia da riga di comando CLI o "
					+ "l' interfaccia grafica GUI?\n");
			
			System.out.println("1 - CLI");
			System.out.println("2 - GUI\n");
			
			
			while(true) {
				String ris = Input.readString();
				try {
					switch(Integer.parseInt(ris)) {
					case 1:
						CLI.avvia();
						return;
					case 2:
						test();
						avviaGUI();
						return;
					default:
						System.out.println("Inserire 1 o 2");
					}
				} catch (NumberFormatException e) {
					System.out.println("Inserire 1 o 2");
				}
			}
		}
		
	}
	
	public static void test() {
		ListaDiArticoli l = new ListaDiArticoli("Lista spesa");
		Articolo a = new Articolo("Testa", 12, "Cibo");
		l.aggiungiArticolo(a);
		l.aggiungiArticolo(new Articolo("Naso", 2, "Acqua"));
		l.rimuoviArticolo(a);
		ListaDiArticoli l2 = new ListaDiArticoli();
		ListaDiArticoli l3 = new ListaDiArticoli();
		GestioneListe.creaLista(l);
		GestioneListe.creaLista(l2);
		GestioneListe.creaLista(l3);
	}
	
	public static void avviaGUI() {
		new GUI();
	}

}
