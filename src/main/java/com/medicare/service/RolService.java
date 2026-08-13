package com.medicare.service;

import com.medicare.domain.Rol;
import java.util.List;
import java.util.Optional;

public interface RolService {
    List<Rol> listar();
    Rol guardar(Rol rol);
    Optional<Rol> buscarPorId(Long id);
    Optional<Rol> buscarPorNombre(String nombre);
    void eliminar(Long id);
    long contarUsuarios(Long rolId);
}
