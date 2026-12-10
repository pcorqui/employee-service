package com.invex.employservice.repositories;

import com.invex.employservice.entity.Asistencia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AsistenciaRepository extends JpaRepository<Asistencia, Long> {
    List<Asistencia> findByFecha(LocalDate fecha);
    Optional<Asistencia> findByEmpleadoIdAndFecha(Long empleadoId, LocalDate fecha);
}
