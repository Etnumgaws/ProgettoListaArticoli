package gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

import main.GestioneListe;
import main.ListaDiArticoli;

/**
 * EventListener per la creazione di liste
 * 
 * @author Robert Andrei Munteanu
 */
public class CreaListaControllo implements ActionListener{

	private ShowListePanel panel;
	
	public CreaListaControllo(ShowListePanel panel) {
		this.panel = panel;
	}
	
	public void actionPerformed(ActionEvent e) {
		String input = new DialogoLista().getInput();
		
		if(input == null) return;
		
		if(input.equals("")) {
			GestioneListe.creaLista(new ListaDiArticoli());
		} else {
			try {
				GestioneListe.creaLista(new ListaDiArticoli(input));				
			} catch (IllegalArgumentException ex) {
				JFrame alert = new JFrame();
				alert.setBounds(300, 300, 300, 100);
				alert.setName("Errore nome duplicato");
				JPanel alertPanel = new AlertPanel("Esiste già una lista con questo nome");
				alert.setContentPane(alertPanel);
				alert.setVisible(true);
			}
		}
		panel.updateView();
	}
	
}
