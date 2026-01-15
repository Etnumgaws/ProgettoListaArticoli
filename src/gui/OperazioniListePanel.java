package gui;

import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JPanel;

/**
 * Pannello che mostra tasto nuova lista e pannello liste
 * 
 * @author Robert Andrei Munteanu
 */
public class OperazioniListePanel extends JPanel {
	
	
	public OperazioniListePanel() {
		setLayout(new BorderLayout());
		
		ShowListePanel showListePanel = new ShowListePanel(); 
		JButton creaListaButton = new JButton("+ Crea Lista");
		
		CreaListaControllo controllo = new CreaListaControllo(showListePanel);
		
		creaListaButton.addActionListener(controllo);
		creaListaButton.setSize(80, 50);
		
		
		add(creaListaButton, BorderLayout.NORTH);
		add(showListePanel, BorderLayout.CENTER);
	}
}
