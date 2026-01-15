package gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

import main.Articolo;
import main.GestioneListe;
import main.ListaDiArticoli;

/**
 * EventListener per le operazioni su articoli.
 * 
 * @author Robert Andrei Munteanu
 */
public class ArticoloControllo implements ActionListener{
	
	private ArticoliPanel panel;
	private ListaDiArticoli lista;
	private Articolo a;
	
	public ArticoloControllo(ArticoliPanel panel, ListaDiArticoli lista, Articolo a) {
		this.panel = panel;
		this.lista = lista;
		this.a = a;
	}
	
	public void actionPerformed(ActionEvent e) {
		
		JButton source = (JButton) e.getSource();

		if(source.getText().equals("Modifica")) {
			String inputs[] = new DialogoArticolo().getInputs();
			
			System.out.println(inputs[1]);
			String nome;
			double prezzo = 0;
			String categoria;
			
			if (inputs == null) return;
			
			if(inputs[0].equals("")) {
				JFrame alert = new JFrame();
				alert.setBounds(300, 300, 300, 100);
				alert.setName("Errore nome vuoto");
				JPanel alertPanel = new AlertPanel("Nome non valido");
				alert.setContentPane(alertPanel);
				alert.setVisible(true);
				return;
			} else {
				nome = inputs[0];
			}
			
			if(inputs[1].equals("")) {
				prezzo = Articolo.DEFAULT_PREZZO;
			} else {
				try {
					prezzo = Double.parseDouble(inputs[1]);
				} catch (NumberFormatException ex) {
					JFrame alert = new JFrame();
					alert.setBounds(300, 300, 300, 100);
					alert.setName("Errore prezzo non valido");
					JPanel alertPanel = new AlertPanel("Prezzo non valido");
					alert.setContentPane(alertPanel);
					alert.setVisible(true);
					return;
				}
			}
			
			if(inputs[2].equals("")) {
				categoria = Articolo.DEFAULT_CATEGORIA;
			} else {
				categoria = inputs[2];
			}
			
			a.setNota(nome);
			a.setPrezzo(prezzo);
			a.setCategoria(categoria);
			
		} else if (source.getText().equals("Cestina")) {
			
			lista.rimuoviArticolo(a);
			
		} else if (source.getText().equals("Ripristina")) {
			
			lista.ripristinaArticolo(a);
			
		} else if (source.getText().equals("Elimina")) {
			
			lista.eliminaArticolo(a);
			
		} else if (source.getText().equals("Aggiungi Articolo")) {
			
			String inputs[] = new DialogoArticolo().getInputs();
			
			String nome;
			double prezzo;
			String categoria;
			
			if (inputs == null) return;
			
			if(inputs[0].equals("")) {
				JFrame alert = new JFrame();
				alert.setBounds(300, 300, 300, 100);
				alert.setName("Errore nome vuoto");
				JPanel alertPanel = new AlertPanel("Nome non valido");
				alert.setContentPane(alertPanel);
				alert.setVisible(true);
				return;
			} else {
				nome = inputs[0];
			}
			
			if(inputs[1].equals("")) {
				prezzo = Articolo.DEFAULT_PREZZO;
			} else {
				try {
					prezzo = Double.parseDouble(inputs[1]);
				} catch (NumberFormatException ex) {
					JFrame alert = new JFrame();
					alert.setBounds(300, 300, 300, 100);
					alert.setName("Errore prezzo non valido");
					JPanel alertPanel = new AlertPanel("Prezzo non valido");
					alert.setContentPane(alertPanel);
					alert.setVisible(true);
					return;
				}
			}
			
			if(inputs[2].equals("")) {
				categoria = Articolo.DEFAULT_CATEGORIA;
			} else {
				categoria = inputs[2];
			}
			
			Articolo a = new Articolo(categoria, prezzo, nome);
			GestioneListe.creaArticolo(a);
			lista.aggiungiArticolo(a);
			
		}
		panel.updateView(lista);
	}

}
