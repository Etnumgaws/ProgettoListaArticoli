package gui;

import java.awt.BorderLayout;
import java.awt.Font;

import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Pannello che da un nome alla pagina e mostra il pannello liste
 */
public class ListePanel extends JPanel {
	
	public ListePanel() {
		setLayout(new BorderLayout());
		
		JLabel nomeLabel = new JLabel("Le tue liste");
		nomeLabel.setFont(nomeLabel.getFont().deriveFont(24f));
		
		JPanel operazioniListePanel = new OperazioniListePanel();
		
		add(nomeLabel, BorderLayout.NORTH);
		add(operazioniListePanel, BorderLayout.CENTER);
	}
}
