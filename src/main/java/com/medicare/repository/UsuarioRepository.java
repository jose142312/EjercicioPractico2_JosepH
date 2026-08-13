package com.medicare.repository;

import com.medicare.domain.Usuario;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmailIgnoreCase(String email);
    List<Usuario> findByRolNombreIgnoreCase(String nombreRol);
    long countByRolId(Long rolId);
    boolean existsByEmailIgnoreCase(String email);
}
