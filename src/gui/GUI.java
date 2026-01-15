package gui;

import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 * Frame base della GUI
 * 
 * @author Robert Andrei Munteanu
 */
public class GUI extends JFrame {

	public GUI() {
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		setName("Gestore Liste");
		
		JPanel homePanel = new ListePanel();
		setContentPane(homePanel);
		setVisible(true);
	}
}
