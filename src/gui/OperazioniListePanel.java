package gui;

import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JPanel;

public class OperazioniListePanel extends JPanel {
	
	public OperazioniListePanel() {
		setLayout(new BorderLayout());
		
		JButton creaListaButton = new JButton("+ Crea Lista");
		creaListaButton.setSize(80, 50);
		
		JPanel showListePanel = new ShowListePanel(); 
		
		add(creaListaButton, BorderLayout.NORTH);
		add(showListePanel, BorderLayout.CENTER);
	}
}
