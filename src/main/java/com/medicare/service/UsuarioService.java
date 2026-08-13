package com.medicare.service;

import com.medicare.domain.Usuario;
import java.util.List;
import java.util.Optional;

public interface UsuarioService {
    List<Usuario> listar();
    Usuario crear(Usuario usuario, boolean enviarCorreo);
    Usuario actualizar(Long id, Usuario datos);
    Optional<Usuario> buscarPorId(Long id);
    Optional<Usuario> buscarPorEmail(String email);
    List<Usuario> buscarPorRol(String rol);
    void eliminar(Long id);
    boolean emailEnUso(String email, Long ignorarId);
}
