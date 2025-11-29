package org.cibertec.MooneysLibreria.model;
import jakarta.persistence.*;

@Entity
@Table(name = "Membresia")
public class Membresia {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_M")
	private Integer id;
	
	private String nombre;
	private String descripcion;
	
	@Column(name = "max_libros_prestamo")
	private Integer maxLibrosPrestamo;
	
	@Column(name = "dias_prestamo")
	private Integer diasPrestamo;
	
	private Double costo;
	
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public Integer getMaxLibrosPrestamo() {
		return maxLibrosPrestamo;
	}
	public void setMaxLibrosPrestamo(Integer maxLibrosPrestamo) {
		this.maxLibrosPrestamo = maxLibrosPrestamo;
	}
	public Integer getDiasPrestamo() {
		return diasPrestamo;
	}
	public void setDiasPrestamo(Integer diasPrestamo) {
		this.diasPrestamo = diasPrestamo;
	}
	public Double getCosto() {
		return costo;
	}
	public void setCosto(Double costo) {
		this.costo = costo;
	}
	
}
