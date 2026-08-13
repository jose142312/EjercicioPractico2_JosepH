package com.medicare.service;

import com.medicare.domain.CitaMedica;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CitaMedicaService {
    List<CitaMedica> listar();
    CitaMedica guardar(CitaMedica cita);
    Optional<CitaMedica> buscarPorId(Long id);
    void eliminar(Long id);
    List<CitaMedica> buscarPorEstado(Boolean activa);
    List<CitaMedica> buscarPorRango(LocalDate inicio, LocalDate fin);
    List<CitaMedica> buscarPorEspecialidad(String texto);
    long contarActivas();
}
