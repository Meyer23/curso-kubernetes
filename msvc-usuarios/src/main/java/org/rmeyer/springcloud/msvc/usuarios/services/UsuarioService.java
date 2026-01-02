package org.rmeyer.springcloud.msvc.usuarios.services;

import org.rmeyer.springcloud.msvc.usuarios.entity.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioService {
    List<Usuario> getAll();
    Optional<Usuario> getById(Long id);
    Usuario save(Usuario usuario);
    Usuario update(Usuario usuario, Long id);
    void delete(Long id);
}