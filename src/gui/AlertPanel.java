package gui;

import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Definisce una classe riutilizzabile che mostra un panello con un messaggio
 * 
 * @author Robert Andrei Munteanu
 */
public class AlertPanel extends JPanel {

	public AlertPanel(String msg) {
		JLabel errore = new JLabel(msg);
		add(errore);
	}
}
