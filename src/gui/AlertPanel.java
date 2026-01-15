package gui;

import javax.swing.JLabel;
import javax.swing.JPanel;

public class AlertPanel extends JPanel {

	public AlertPanel(String msg) {
		JLabel errore = new JLabel(msg);
		add(errore);
	}
}
