package main;

/**
 * Definisce l'oggetto articolo composto da nota, prezzo e categoria.
 * Ha una costante statica che viene usata come nome di default per
 * le categorie che non vengono passate nei costruttori
 * 
 * @author Robert Andrei Munteanu
 */
public class Articolo {
	
	private String categoria;
	private float prezzo;
	private String nota;
	
	private static final String DEFAULT_CATEGORIA = "Non categorizzato";
	
	//TODO: Considerare di usare un builder per non usare multipli costruttori
	public Articolo() {
		this(DEFAULT_CATEGORIA, 0, "");
	}
	
	public Articolo(String nota) {
		this(DEFAULT_CATEGORIA, 0, nota);
	}
	
	public Articolo(float prezzo, String nota) {
		this(DEFAULT_CATEGORIA, prezzo, nota);
	}
	
	public Articolo(String categoria, float prezzo, String nota) {
		this.categoria = categoria;
		this.prezzo = prezzo;
		this.nota = nota;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public float getPrezzo() {
		return prezzo;
	}

	public void setPrezzo(float prezzo) {
		this.prezzo = prezzo;
	}

	public String getNota() {
		return nota;
	}

	public void setNota(String nota) {
		this.nota = nota;
	}
	
	
}
