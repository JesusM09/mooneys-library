package org.cibertec.MooneysLibreria.model;

import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "Prestamos")
public class Prestamo {

	 	@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "ID_P")
	    private Integer Id_P;
	 	
	    @OneToMany
	    @JoinColumn(name = "ID_L")
	    private Libros libros;

	    @OneToMany
	    @JoinColumn(name = "ID_C")
	    private Clientes clientes;
	    
	    @OneToMany
	    @JoinColumn(name = "ID_U")
	    private Usuarios usuarios;
	    
	    private Date Fecha_P;
	    
	    private Date Fecha_D;

	    
		public Integer getId_P() {
			return Id_P;
		}

		public void setId_P(Integer id_P) {
			Id_P = id_P;
		}

		public Libros getLibros() {
			return libros;
		}

		public void setLibros(Libros libros) {
			this.libros = libros;
		}

		public Clientes getClientes() {
			return clientes;
		}

		public void setClientes(Clientes clientes) {
			this.clientes = clientes;
		}

		public Usuarios getUsuarios() {
			return usuarios;
		}

		public void setUsuarios(Usuarios usuarios) {
			this.usuarios = usuarios;
		}

		public Date getFecha_P() {
			return Fecha_P;
		}

		public void setFecha_P(Date fecha_P) {
			Fecha_P = fecha_P;
		}

		public Date getFecha_D() {
			return Fecha_D;
		}

		public void setFecha_D(Date fecha_D) {
			Fecha_D = fecha_D;
		}
	    
}
