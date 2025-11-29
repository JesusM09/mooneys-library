package org.cibertec.MooneysLibreria.repository;

import java.util.*;

import org.cibertec.MooneysLibreria.model.Libros;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibroRepository extends JpaRepository<Libros, Integer>{
	
	List<Libros> findByIsbn(String Isbn);
	List<Libros> findByName(String titulo);
	
}
