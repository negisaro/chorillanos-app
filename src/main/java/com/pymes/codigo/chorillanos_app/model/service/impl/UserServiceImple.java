package com.pymes.codigo.chorillanos_app.model.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pymes.codigo.chorillanos_app.model.entity.Rol;
import com.pymes.codigo.chorillanos_app.model.entity.Usuario;
import com.pymes.codigo.chorillanos_app.model.repository.RolRepository;
import com.pymes.codigo.chorillanos_app.model.repository.UsuarioRepository;
import com.pymes.codigo.chorillanos_app.model.service.UserService;

@Service
public class UserServiceImple implements UserService {

	@Autowired
	private UsuarioRepository usuarioRepository;

	@Autowired
	private RolRepository rolRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	@Transactional(readOnly = true)
	public List<Usuario> findAll() {
		return (List<Usuario>) usuarioRepository.findAll();
	}

	@Override
	@Transactional
	public Usuario save(Usuario user) {

		Optional<Rol> optionalRoleUser = rolRepository.findByName("ROLE_USER");
		List<Rol> roles = new ArrayList<>();
		optionalRoleUser.ifPresent(roles::add);

		if (user.isAdmin()) {
			Optional<Rol> optionalRoleAdmin = rolRepository.findByName("ROLE_ADMIN");
			optionalRoleAdmin.ifPresent(roles::add);
		}

		user.setRoles(roles);
		user.setPassword(passwordEncoder.encode(user.getPassword()));

		return usuarioRepository.save(user);
	}

	@Override
	public boolean existsByUsername(String username) {

		return usuarioRepository.existsByUsername(username);
	}

	@Override
	@Transactional(readOnly = true)
	public Page<Usuario> findAll(Pageable pageable) {
		return this.usuarioRepository.findAll(pageable);
	}

	@Transactional(readOnly = true)
	@Override
	public Optional<Usuario> findById(Long id) {
		return usuarioRepository.findById(id);
	}
	
	@Transactional
	@Override
	public Optional<Usuario> delete(Long id) {
		Optional<Usuario> userOptional = usuarioRepository.findById(id);
		userOptional.ifPresent(userDb -> {
			usuarioRepository.delete(userDb);
		});
		return userOptional;
	}

}