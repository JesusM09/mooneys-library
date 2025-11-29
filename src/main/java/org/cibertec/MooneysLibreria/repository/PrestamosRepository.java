package org.cibertec.MooneysLibreria.repository;

import java.util.*;

import org.cibertec.MooneysLibreria.model.Prestamo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PrestamosRepository extends JpaRepository<Prestamo, Integer>{

	List<Prestamo> findByCodigo(Integer Id_P);
	List<Prestamo> findByFechaPrestamoBetween(Date Fecha_P, Date Fecha_D);
	
}
