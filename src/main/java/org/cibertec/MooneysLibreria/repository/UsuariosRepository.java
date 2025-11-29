package org.cibertec.MooneysLibreria.repository;

import java.util.Optional;

import org.cibertec.MooneysLibreria.model.Usuarios;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuariosRepository extends JpaRepository<Usuarios, Integer>{
	
	Optional<Usuarios> findByEmail(String email);
	
}
