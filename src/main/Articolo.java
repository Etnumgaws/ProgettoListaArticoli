package main;

import java.util.Objects;

/**
 * Definisce l'oggetto articolo composto da nota, prezzo e categoria.
 * Ha una costante statica che viene usata come nome di default per
 * le categorie che non vengono passate nei costruttori
 * 
 * @author Robert Andrei Munteanu
 */
public class Articolo {
	
	private String categoria;
	private double prezzo;
	private String nota;
	
	public static final String DEFAULT_CATEGORIA = "Non categorizzato";
	public static final double DEFAULT_PREZZO = 0;
	
	//TODO: Considerare di usare un builder per non usare multipli costruttori
	public Articolo() {
		this(DEFAULT_CATEGORIA, 0, "");
	}
	
	public Articolo(String nota) {
		this(DEFAULT_CATEGORIA, 0, nota);
	}
	
	public Articolo(double prezzo, String nota) {
		this(DEFAULT_CATEGORIA, prezzo, nota);
	}
	
	public Articolo(String categoria, double prezzo, String nota) {
		this.categoria = categoria;
		this.prezzo = prezzo;
		this.nota = nota;
	}

	@Override
	public String toString() {
		return "\tNome: " + nota + "\n\tCategoria: " + categoria + "\n\tPrezzo: " + prezzo;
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
