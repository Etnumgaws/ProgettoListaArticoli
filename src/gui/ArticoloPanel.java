package gui;

import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import main.Articolo;

public class ArticoloPanel extends JPanel {

	public ArticoloPanel(Articolo a, boolean eliminato) {
		setLayout(new FlowLayout());
		
		JLabel articoloLabel = new JLabel(a.toString());
		add(articoloLabel);
		JButton modificaArticolo = new JButton("Modifica");
		add(modificaArticolo);
		if (!eliminato) {
			JButton eliminaArticolo = new JButton("Cestina");
			add(eliminaArticolo);
		} else {
			JButton ripristinaArticolo = new JButton("Ripristina");
			add(ripristinaArticolo);
		}
	}
}
