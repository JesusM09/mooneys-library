package org.cibertec.MooneysLibreria.repository;

import java.util.*;

import org.cibertec.MooneysLibreria.model.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Membresias extends JpaRepository<Membresias, Integer>{

	List<Membresia> findByName(String nombre);
	
}
