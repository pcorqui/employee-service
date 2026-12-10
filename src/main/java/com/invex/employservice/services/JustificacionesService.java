package com.invex.employservice.services;

import com.invex.employservice.dto.JustificacionesRequest;
import com.invex.employservice.entity.Asistencia;
import com.invex.employservice.entity.Employee;
import com.invex.employservice.entity.Justificacion;
import com.invex.employservice.enums.EstatusAsistencia;
import com.invex.employservice.repositories.AsistenciaRepository;
import com.invex.employservice.repositories.EmployeeRepository;
import com.invex.employservice.repositories.JustificacionesRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class JustificacionesService {

    private final JustificacionesRepository justificacionRepo;
    private final AsistenciaRepository asistenciaRepo;
    private final EmployeeRepository empleadoRepo;

    public JustificacionesService(JustificacionesRepository justificacionRepo,
                                AsistenciaRepository asistenciaRepo,
                                EmployeeRepository empleadoRepo) {
        this.justificacionRepo = justificacionRepo;
        this.asistenciaRepo = asistenciaRepo;
        this.empleadoRepo = empleadoRepo;
    }

    public List<Justificacion> listarTodas() {
        return justificacionRepo.findAll();
    }

    @Transactional
    public Justificacion crearJustificacion(JustificacionesRequest req) {
        Employee empleado = empleadoRepo.findById(req.empleadoId())
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));

        Justificacion justificacion = new Justificacion();
        justificacion.setEmpleado(empleado);
        justificacion.setFechaInicio(req.fechaInicio());
        justificacion.setFechaFin(req.fechaFin());
        justificacion.setMotivo(req.motivo());
        justificacion.setDescripcion(req.descripcion());
        justificacion.setEstatusAprobacion("APROBADA"); // O "PENDIENTE" si requiere revisión

        Justificacion guardada = justificacionRepo.save(justificacion);

        // Actualiza o crea los registros de asistencia como JUSTIFICADA en el rango de fechas
        aplicarJustificacionEnAsistencias(empleado, req.fechaInicio(), req.fechaFin());

        return guardada;
    }

    private void aplicarJustificacionEnAsistencias(Employee empleado, LocalDate inicio, LocalDate fin) {
        for (LocalDate fecha = inicio; !fecha.isAfter(fin); fecha = fecha.plusDays(1)) {
            LocalDate fechaActual = fecha;
            Asistencia asistencia = asistenciaRepo
                    .findByEmpleadoIdAndFecha(empleado.getId(), fechaActual)
                    .orElse(new Asistencia());

            asistencia.setEmpleado(empleado);
            asistencia.setFecha(fechaActual);
            asistencia.setEstatus(EstatusAsistencia.JUSTIFICADA);
            asistencia.setMetodoRegistro("JUSTIFICACION");
            asistenciaRepo.save(asistencia);
        }
    }
}
