package main;

import jbook.util.Input;

public class Applicazione {

	public static void main(String[] args) {
		
		while (true) {
			System.out.println("Vuoi usare l' intefaccia da riga di comando CLI o "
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
						//TODO: GUI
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

}
