package gui;

import javax.swing.JComponent;
import javax.swing.JOptionPane;
import javax.swing.JLabel;
import javax.swing.JTextField;

/**
 * Pannello di dialogo per input per articoli
 * 
 * #@author Robert Andrei Munteanu
 */
public class DialogoArticolo {

	private JTextField nome, prezzo, categoria;
	private JComponent[] inputs;
	
	public DialogoArticolo() {
		this.nome = new JTextField(20);
		this.prezzo = new JTextField(20);
		this.categoria = new JTextField(20);
		nome.setText("");
		prezzo.setText("");
		categoria.setText("");
		this.inputs = new JComponent[]
				{
						new JLabel("Nome"), nome,
						new JLabel("Prezzo"), prezzo,
						new JLabel("Categoria"), categoria
				};
	}
	
	public String[] getInputs() {
		String res[] = new String[3];
		
		int result = JOptionPane.showConfirmDialog(
				null, inputs, "Articolo (nome obbligatorio)", JOptionPane.CANCEL_OPTION);
		
		if(result == JOptionPane.OK_OPTION) {
			res[0] = nome.getText();
			res[1] = prezzo.getText();
			System.out.println(res[1]);
			res[2] = categoria.getText();
			return res;
		} else {
			return null;
		}
	}
}
