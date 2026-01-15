package gui;

import java.awt.FlowLayout;

import javax.swing.JPanel;

import main.GestioneListe;
import main.ListaDiArticoli;

/**
 * Pannello che mostra tutte le liste
 * 
 * @author Robert Andrei Munteanu
 */
public class ShowListePanel extends JPanel {

	public ShowListePanel() {
		setLayout(new FlowLayout());
		
		for (ListaDiArticoli lista: GestioneListe.getListe().values()) {
			JPanel listaPanel = new ListaPanel(this, lista);
			add(listaPanel);
		}
	}
	
	public void updateView() {
		removeAll();
		
		for (ListaDiArticoli lista: GestioneListe.getListe().values()) {
			JPanel listaPanel = new ListaPanel(this, lista);
			add(listaPanel);
		}
		revalidate();
		repaint();
	}
}
