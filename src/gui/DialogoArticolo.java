package gui;

import javax.swing.JComponent;
import javax.swing.JOptionPane;
import javax.swing.JLabel;
import javax.swing.JTextField;

import main.Articolo;

/**
 * Pannello di dialogo per input per articoli
 * 
 * #@author Robert Andrei Munteanu
 */
public class DialogoArticolo {

	private JTextField nome, prezzo, categoria;
	private JComponent[] inputs;
	private Articolo a;
	
	public DialogoArticolo(Articolo a) {
		this.nome = new JTextField(20);
		this.prezzo = new JTextField(20);
		this.categoria = new JTextField(20);
		this.a = a;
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
	
	public String[] getInputs(boolean modifica) {
		if (modifica) {
			nome.setText(a.getNota());
			prezzo.setText(Double.toString(a.getPrezzo()));
			categoria.setText(a.getCategoria());
		}
		String res[] = new String[3];
		
		int result = JOptionPane.showConfirmDialog(
				null, inputs, "Articolo (nome obbligatorio)", JOptionPane.CANCEL_OPTION);
		
		if(result == JOptionPane.OK_OPTION) {
			res[0] = nome.getText();
			res[1] = prezzo.getText();
			res[2] = categoria.getText();
			return res;
		} else {
			return null;
		}
	}
}
