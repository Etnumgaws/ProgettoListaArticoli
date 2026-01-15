package main;

import gui.GUI;
import jbook.util.Input;

/**
 * Classe main da cui parte l'applicazione.
 * Viene usata per scegliere quale tipo di interfaccia
 * usare e per avviarla
 * 
 * @author Robert Andrei Munteanu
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
	
	private static void avviaGUI() {
		new GUI();
	}
}
