package gui;

import java.awt.FlowLayout;

import javax.swing.JPanel;

import main.GestioneListe;
import main.ListaDiArticoli;

public class ShowListePanel extends JPanel {

	public ShowListePanel() {
		setLayout(new FlowLayout());
		
		for (ListaDiArticoli lista: GestioneListe.getListe().values()) {
			JPanel listaPanel = new ListaPanel(lista);
			add(listaPanel);
		}
	}
	
}
