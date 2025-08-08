package com.pymes.codigo.chorillanos_app.model.repository;

import java.util.Optional;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;
import com.pymes.codigo.chorillanos_app.model.entity.Rol;

@Repository
public interface RolRepository extends PagingAndSortingRepository<Rol, Long> {

	/**
	 * Busca un rol por su nombre.
	 * 
	 * @param name nombre del rol
	 * @return un Optional con el rol si existe, vacío si no
	 */
	Optional<Rol> findByName(String name);

}
