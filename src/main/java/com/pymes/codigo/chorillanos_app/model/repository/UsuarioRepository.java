package com.pymes.codigo.chorillanos_app.model.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import com.pymes.codigo.chorillanos_app.model.entity.Usuario;

@Repository
public interface UsuarioRepository extends PagingAndSortingRepository<Usuario, Long>, CrudRepository<Usuario, Long> {

	/**
	 * Verifica si existe un usuario con el username dado.
	 */
	boolean existsByUsername(String username);

	/**
	 * Busca un usuario por su username.
	 */
	Optional<Usuario> findByUsername(String username);

	/**
	 * Obtiene todos los usuarios con paginación.
	 */
	@SuppressWarnings("null")
	Page<Usuario> findAll(Pageable pageable);

}
