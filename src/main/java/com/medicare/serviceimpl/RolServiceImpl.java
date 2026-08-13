package com.medicare.serviceimpl;

import com.medicare.domain.Rol;
import com.medicare.repository.RolRepository;
import com.medicare.repository.UsuarioRepository;
import com.medicare.service.RolService;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class RolServiceImpl implements RolService {
    private final RolRepository rolRepository;
    private final UsuarioRepository usuarioRepository;

    public RolServiceImpl(RolRepository rolRepository, UsuarioRepository usuarioRepository) {
        this.rolRepository = rolRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Override public List<Rol> listar() { return rolRepository.findAll(); }
    @Override public Rol guardar(Rol rol) {
        rol.setNombre(rol.getNombre().trim().toUpperCase());
        return rolRepository.save(rol);
    }
    @Override public Optional<Rol> buscarPorId(Long id) { return rolRepository.findById(id); }
    @Override public Optional<Rol> buscarPorNombre(String nombre) { return rolRepository.findByNombreIgnoreCase(nombre); }
    @Override public void eliminar(Long id) { rolRepository.deleteById(id); }
    @Override public long contarUsuarios(Long rolId) { return usuarioRepository.countByRolId(rolId); }
}
