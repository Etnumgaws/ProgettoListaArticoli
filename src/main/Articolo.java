package main;

import java.util.Objects;

/**
 * Definisce l'oggetto articolo composto da nota, prezzo e categoria con le sue funzionalita'.
 * Ha una costante statica che viene usata come nome di default per
 * le categorie che non vengono passate nei costruttori e una per il prezzo
 * 
 * @author Robert Andrei Munteanu
 */
public class Articolo {
	
	private String categoria;
	private double prezzo;
	private String nota;
	
	/**
	 * Categoria usata di default quando non specificata
	 */
	public static final String DEFAULT_CATEGORIA = "Non categorizzato";
	/**
	 * Prezzo usato di default quando non specificato
	 */
	public static final double DEFAULT_PREZZO = 0;
	
	
	public Articolo() {
		this(DEFAULT_CATEGORIA, DEFAULT_PREZZO, "");
	}
	
	public Articolo(String nota) {
		this(DEFAULT_CATEGORIA, DEFAULT_PREZZO, nota);
	}
	
	public Articolo(double prezzo, String nota) {
		this(DEFAULT_CATEGORIA, prezzo, nota);
	}
	
	/**
	 * Crea un articolo con categoria, prezzo e nota specificati.
	 * 
	 * @param categoria categoria dell'articolo
	 * @param prezzo prezzo dell'articolo
	 * @param nota descrizione o nome dell'articolo
	 */
	public Articolo(String categoria, double prezzo, String nota) {
		this.categoria = categoria;
		this.prezzo = prezzo;
		this.nota = nota;
	}

	/**
	 * Stampa nota, categoria e prezzo formattati con tab e newline
	 */
	@Override
	public String toString() {
		return "\t Nome: " + nota + "\n\t Categoria: " + categoria + "\n\t Prezzo: " + prezzo;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public double getPrezzo() {
		return prezzo;
	}

	public void setPrezzo(double prezzo) {
		this.prezzo = prezzo;
	}

	public String getNota() {
		return nota;
	}

	public void setNota(String nota) {
		this.nota = nota;
	}

	
	@Override
	public int hashCode() {
		return Objects.hash(categoria, nota, prezzo);
	}

	/**
	 * Due articoli sono considerati uguali se hanno
	 * stessa categoria, nota e prezzo.
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Articolo other = (Articolo) obj;
		return Objects.equals(categoria, other.categoria) && Objects.equals(nota, other.nota)
				&& Double.doubleToLongBits(prezzo) == Double.doubleToLongBits(other.prezzo);
	}
	
	
	
}
