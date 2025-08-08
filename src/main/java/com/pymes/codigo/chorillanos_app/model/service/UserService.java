package com.pymes.codigo.chorillanos_app.model.service;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.pymes.codigo.chorillanos_app.model.entity.Usuario;

public interface UserService {

    /**
     * Obtiene la lista de todos los usuarios.
     * 
     * @return lista de usuarios
     */
    List<Usuario> findAll();

    /**
     * Guarda o actualiza un usuario.
     * 
     * @param user usuario a guardar
     * @return usuario guardado
     */
    Usuario save(Usuario user);

    /**
     * Verifica si existe un usuario con el username dado.
     * 
     * @param username nombre de usuario
     * @return true si existe, false si no
     */
    boolean existsByUsername(String username);

    /**
     * Obtiene los usuarios de forma paginada.
     * 
     * @param pageable información de paginación
     * @return página de usuarios
     */
    Page<Usuario> findAll(Pageable pageable);

    /**
     * Busca un usuario por su id.
     * 
     * @param id identificador del usuario
     * @return Optional con el usuario si existe, vacío si no
     */
    Optional<Usuario> findById(Long id);

    /**
     * Elimina un usuario por su id.
     * 
     * @param id identificador del usuario
     * @return Optional con el usuario eliminado si existía, vacío si no
     */
    Optional<Usuario> delete(Long id);

}
