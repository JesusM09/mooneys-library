package org.cibertec.MooneysLibreria.repository;

import java.util.*;

import org.cibertec.MooneysLibreria.model.Clientes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientesRepository extends JpaRepository<Clientes, Integer>{

	List<Clientes> findByDni(String dni);

	List<Clientes> findByEmail(String email);
	
}
