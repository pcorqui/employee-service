package com.invex.employservice.repositories;

import com.invex.employservice.entity.Justificacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JustificacionesRepository extends JpaRepository<Justificacion, Long> {
    List<Justificacion> findByEmpleadoId(Long empleadoId);
    List<Justificacion> findByEstatusAprobacion(String estatus);
}
