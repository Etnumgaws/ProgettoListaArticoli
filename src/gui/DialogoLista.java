package gui;

import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

/**
 * Pannello di dialogo per input per liste
 * 
 * #@author Robert Andrei Munteanu
 */
public class DialogoLista {

	private JTextField nome;
	private JComponent[] input;
	
	public DialogoLista() {
		nome = new JTextField(20);
		nome.setText("");
		input = new JComponent[] {new JLabel("Nome"), nome};
	}
	
	public String getInput() {
		String res = "";
		int result = JOptionPane.showConfirmDialog(
						null,
						input,
						"Nome (vuoto=default)",
						JOptionPane.CANCEL_OPTION
						);
		if(result == JOptionPane.OK_OPTION) {
			res = nome.getText();
			return res;
		} else {
			return null;
		}
	}
}
