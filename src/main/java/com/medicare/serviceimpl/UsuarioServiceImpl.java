package com.medicare.serviceimpl;

import com.medicare.domain.Usuario;
import com.medicare.repository.UsuarioRepository;
import com.medicare.service.CorreoService;
import com.medicare.service.UsuarioService;
import java.util.List;
import java.util.Optional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioServiceImpl implements UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final CorreoService correoService;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder, CorreoService correoService) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.correoService = correoService;
    }

    @Override public List<Usuario> listar() { return usuarioRepository.findAll(); }

    @Override
    @Transactional
    public Usuario crear(Usuario usuario, boolean enviarCorreo) {
        usuario.setEmail(usuario.getEmail().trim().toLowerCase());
        usuario.setNombre(usuario.getNombre().trim());
        if (usuario.getActivo() == null) usuario.setActivo(true);
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        Usuario guardado = usuarioRepository.save(usuario);
        if (enviarCorreo) correoService.enviarBienvenida(guardado);
        return guardado;
    }

    @Override
    @Transactional
    public Usuario actualizar(Long id, Usuario datos) {
        Usuario existente = usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        existente.setNombre(datos.getNombre().trim());
        existente.setEmail(datos.getEmail().trim().toLowerCase());
        existente.setRol(datos.getRol());
        existente.setActivo(Boolean.TRUE.equals(datos.getActivo()));
        if (datos.getPassword() != null && !datos.getPassword().isBlank()) {
            existente.setPassword(passwordEncoder.encode(datos.getPassword()));
        }
        return usuarioRepository.save(existente);
    }

    @Override public Optional<Usuario> buscarPorId(Long id) { return usuarioRepository.findById(id); }
    @Override public Optional<Usuario> buscarPorEmail(String email) { return usuarioRepository.findByEmailIgnoreCase(email); }
    @Override public List<Usuario> buscarPorRol(String rol) { return usuarioRepository.findByRolNombreIgnoreCase(rol); }
    @Override public void eliminar(Long id) { usuarioRepository.deleteById(id); }

    @Override
    public boolean emailEnUso(String email, Long ignorarId) {
        Optional<Usuario> encontrado = usuarioRepository.findByEmailIgnoreCase(email);
        return encontrado.isPresent() && (ignorarId == null || !encontrado.get().getId().equals(ignorarId));
    }
}
