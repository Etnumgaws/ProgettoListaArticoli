package gui;

import java.awt.Dimension;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import main.Articolo;
import main.ListaDiArticoli;

/**
 * Panello che mostra un articolo e i bottoni per eseguirci operazioni
 * 
 * @author Robert Andrei Munteanu
 */
public class ArticoloPanel extends JPanel {

	public ArticoloPanel(ArticoliPanel panel, Articolo a, boolean eliminato, ListaDiArticoli lista) {
		setLayout(new FlowLayout());
		setMaximumSize(new Dimension(600, 40));
		
		ArticoloControllo controllo = new ArticoloControllo(panel, lista, a);
		
		JLabel articoloLabel = new JLabel(a.toString());
		articoloLabel.setFont(getFont().deriveFont(16f));
		add(articoloLabel);
		JButton modificaArticolo = new JButton("Modifica");
		modificaArticolo.addActionListener(controllo);
		add(modificaArticolo);
		
		if (!eliminato) {
			JButton eliminaArticolo = new JButton("Cestina");
			eliminaArticolo.addActionListener(controllo);
			add(eliminaArticolo);
		} else {
			JButton ripristinaArticolo = new JButton("Ripristina");
			ripristinaArticolo.addActionListener(controllo);
			add(ripristinaArticolo);
			JButton eliminaArticolo = new JButton("Elimina");
			eliminaArticolo.addActionListener(controllo);
			add(eliminaArticolo);
		}
	}
}
