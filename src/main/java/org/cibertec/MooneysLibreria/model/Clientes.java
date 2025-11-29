package org.cibertec.MooneysLibreria.model;
import jakarta.persistence.*;

@Entity
@Table(name = "Clientes")
public class Clientes {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_C")
    private Integer id;

    @Column(unique = true)
    private String dni;

    private String nombre;
    private String apellido;
    private String telefono;
    private String direccion;

    @Column(unique = true)
    private String email;

    /*
    @ManyToOne
    @JoinColumn(name = "ID_M")
    private Membresias membresia;

	*/
    // GETTERS AND SETTERS

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    

  /*  public Membresias getMembresia() {
        return membresia;
    }

    public void setMembresia(Membresias membresia) {
        this.membresia = membresia;
    }*/
	
}
