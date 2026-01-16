package gui;

import java.awt.Component;
import java.awt.Dimension;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import main.Articolo;
import main.ListaDiArticoli;

/**
 * Pannello che mostra tutti gli articoli in una lista con un bottone per aggiungerne altri
 * 
 * @author Robert Andrei Munteanu
 */
public class ArticoliPanel extends JPanel {

	public ArticoliPanel(ListaDiArticoli lista) {
		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		
		ArticoloControllo controllo = new ArticoloControllo(this, lista, null);
		
		JButton aggiungiButton = new JButton("+ Aggiungi Articolo");
		aggiungiButton.setAlignmentX(Component.CENTER_ALIGNMENT);
		aggiungiButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, aggiungiButton.getPreferredSize().height));
		aggiungiButton.addActionListener(controllo);
		add(aggiungiButton);
		JLabel spesaLabel = new JLabel("Salvati");
		spesaLabel.setFont(getFont().deriveFont(16f));
		add(spesaLabel);
		for (Articolo a: lista.getListaSpesa()) {
			JPanel articoloPanel = new ArticoloPanel(this, a, false, lista);
			add(articoloPanel);
		}
		JLabel cancellatiLabel = new JLabel("Cestino");
		cancellatiLabel.setFont(getFont().deriveFont(16f));
		add(cancellatiLabel);
		for (Articolo a: lista.getListaCancellati()) {
			JPanel articoloPanel = new ArticoloPanel(this, a, true, lista);
			add(articoloPanel);
		}
		
	}
	
	public void updateView(ListaDiArticoli lista) {
		removeAll();
		
		ArticoloControllo controllo = new ArticoloControllo(this, lista, null);
		
		JButton aggiungiButton = new JButton("+ Aggiungi Articolo");
		aggiungiButton.setAlignmentX(Component.CENTER_ALIGNMENT);
		aggiungiButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, aggiungiButton.getPreferredSize().height));
		aggiungiButton.addActionListener(controllo);
		add(aggiungiButton);
		JLabel spesaLabel = new JLabel("Salvati");
		spesaLabel.setFont(getFont().deriveFont(16f));
		add(spesaLabel);
		for (Articolo a: lista.getListaSpesa()) {
			JPanel articoloPanel = new ArticoloPanel(this, a, false, lista);
			add(articoloPanel);
		}
		JLabel cancellatiLabel = new JLabel("Cestino");
		cancellatiLabel.setFont(getFont().deriveFont(16f));
		add(cancellatiLabel);
		for (Articolo a: lista.getListaCancellati()) {
			JPanel articoloPanel = new ArticoloPanel(this, a, true, lista);
			add(articoloPanel);
		}
		
		revalidate();
		repaint();
	}
}
