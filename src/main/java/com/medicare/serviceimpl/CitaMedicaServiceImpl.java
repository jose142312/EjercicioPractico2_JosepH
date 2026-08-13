package com.medicare.serviceimpl;

import com.medicare.domain.CitaMedica;
import com.medicare.repository.CitaMedicaRepository;
import com.medicare.service.CitaMedicaService;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class CitaMedicaServiceImpl implements CitaMedicaService {
    private final CitaMedicaRepository citaRepository;

    public CitaMedicaServiceImpl(CitaMedicaRepository citaRepository) {
        this.citaRepository = citaRepository;
    }

    @Override public List<CitaMedica> listar() { return citaRepository.findAll(); }
    @Override public CitaMedica guardar(CitaMedica cita) { return citaRepository.save(cita); }
    @Override public Optional<CitaMedica> buscarPorId(Long id) { return citaRepository.findById(id); }
    @Override public void eliminar(Long id) { citaRepository.deleteById(id); }
    @Override public List<CitaMedica> buscarPorEstado(Boolean activa) { return citaRepository.findByActiva(activa); }
    @Override public List<CitaMedica> buscarPorRango(LocalDate inicio, LocalDate fin) { return citaRepository.findByFechaBetween(inicio, fin); }
    @Override public List<CitaMedica> buscarPorEspecialidad(String texto) { return citaRepository.buscarPorEspecialidad(texto); }
    @Override public long contarActivas() { return citaRepository.countByActivaTrue(); }
}
