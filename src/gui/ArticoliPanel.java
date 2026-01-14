package gui;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

import main.Articolo;
import main.ListaDiArticoli;

public class ArticoliPanel extends JPanel {

	public ArticoliPanel(ListaDiArticoli lista) {
		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		
		JLabel spesaLabel = new JLabel("Salvati");
		add(spesaLabel);
		for (Articolo a: lista.getListaSpesa()) {
			JPanel articoloPanel = new ArticoloPanel(a, false);
			add(articoloPanel);
		}
		JLabel cancellatiLabel = new JLabel("Cestino");
		add(cancellatiLabel);
		for (Articolo a: lista.getListaCancellati()) {
			JPanel articoloPanel = new ArticoloPanel(a, true);
			add(articoloPanel);
		}
		
	}
}
