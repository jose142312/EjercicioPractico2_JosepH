package com.medicare.repository;

import com.medicare.domain.CitaMedica;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CitaMedicaRepository extends JpaRepository<CitaMedica, Long> {
    List<CitaMedica> findByActiva(Boolean activa);
    List<CitaMedica> findByFechaBetween(LocalDate inicio, LocalDate fin);

    @Query("SELECT c FROM CitaMedica c WHERE LOWER(c.especialidad) LIKE LOWER(CONCAT('%', :texto, '%'))")
    List<CitaMedica> buscarPorEspecialidad(@Param("texto") String texto);

    long countByActivaTrue();
}
