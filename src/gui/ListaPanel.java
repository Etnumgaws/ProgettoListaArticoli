package gui;

import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Color;
import java.awt.GridBagConstraints;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import main.GestioneListe;
import main.ListaDiArticoli;

/**
 * Pannello che mostra una lista e i suoi bottoni per eseguirci operazioni
 * 
 * @author Robert Andrei Munteanu
 */
public class ListaPanel extends JPanel {

	ShowListePanel panel;
	
	public ListaPanel(ShowListePanel panel, ListaDiArticoli lista) {
		this.panel = panel;
		setLayout(new GridBagLayout());
		setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));
		
		GridBagConstraints c = new GridBagConstraints();
		c.insets = new Insets(10, 10, 10, 10);
		
		JLabel nomeLista = new JLabel(lista.getNome());
		nomeLista.setFont(nomeLista.getFont().deriveFont(14f));
		c.gridx = 0;
		c.gridy = 0;
		add(nomeLista, c);
		
		JButton apriButton = new JButton("Apri");
		
		apriButton.addActionListener(e -> {
			JFrame dettagliLista = new JFrame(lista.getNome());
			dettagliLista.setContentPane(new ArticoliPanel(lista));
			dettagliLista.setSize(700, 500);
		    dettagliLista.setLocationRelativeTo(null);
		    dettagliLista.setVisible(true);
		});
		
		c.gridx = 0;
		c.gridy = 1;
		add(apriButton, c);
		
		JButton eliminaButton = new JButton("Elimina");
		eliminaButton.addActionListener(e -> {
			GestioneListe.eliminaLista(lista.getNome());
			panel.updateView();
		});
		c.gridx = 0;
		c.gridy = 2;
		add(eliminaButton, c);
	}
	
}
