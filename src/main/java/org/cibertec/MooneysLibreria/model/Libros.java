package org.cibertec.MooneysLibreria.model;
import jakarta.persistence.*;

@Entity
@Table(name = "Libros")
public class Libros {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "ID_L")
	    private Integer id;

	    @Column(name = "Titulo", length = 100, nullable = false)
	    private String titulo;

	    @Column(name = "Autor", length = 100, nullable = false)
	    private String autor;

	    @Column(name = "ISBN", length = 15, unique = true)
	    private String isbn;

	    @Column(name = "Stock", nullable = false)
	    private Integer stock;

	    @Column(name = "URL", length = 255)
	    private String url;

	    @Column(name = "Sinopsis", columnDefinition = "TEXT")
	    private String sinopsis;

	    public Libros() {
	    }

	    public Integer getId() {
	        return this.id;
	    }

	    public void setId(Integer id) {
	        this.id = id;
	    }

	    public String getTitulo() {
	        return this.titulo;
	    }

	    public void setTitulo(String titulo) {
	        this.titulo = titulo;
	    }

	    public String getAutor() {
	        return this.autor;
	    }

	    public void setAutor(String autor) {
	        this.autor = autor;
	    }

	    public String getIsbn() {
	        return this.isbn;
	    }

	    public void setIsbn(String isbn) {
	        this.isbn = isbn;
	    }

	    public Integer getStock() {
	        return this.stock;
	    }

	    public void setStock(Integer stock) {
	        this.stock = stock;
	    }

	    public String getUrl() {
	        return this.url;
	    }

	    public void setUrl(String url) {
	        this.url = url;
	    }

	    public String getSinopsis() {
	        return this.sinopsis;
	    }

	    public void setSinopsis(String sinopsis) {
	        this.sinopsis = sinopsis;
	    }
}
