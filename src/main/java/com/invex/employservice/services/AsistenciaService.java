package com.invex.employservice.services;

import com.invex.employservice.dto.AsistenciaRequest;
import com.invex.employservice.entity.Employee;
import com.invex.employservice.enums.EstatusAsistencia;
import com.invex.employservice.repositories.AsistenciaRepository;
import com.invex.employservice.repositories.EmployeeRepository;
import org.springframework.stereotype.Service;
import com.invex.employservice.entity.Asistencia;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class AsistenciaService {

    private final AsistenciaRepository asistenciaRepo;
    private final EmployeeRepository empleadoRepo;

    public AsistenciaService(AsistenciaRepository asistenciaRepo, EmployeeRepository empleadoRepo) {
        this.asistenciaRepo = asistenciaRepo;
        this.empleadoRepo = empleadoRepo;
    }

    public List<Asistencia> obtenerPorFecha(LocalDate fecha) {
        return asistenciaRepo.findByFecha(fecha);
    }

    @Transactional
    public Asistencia registrarOActualizar(AsistenciaRequest req) {
        Employee empleado = empleadoRepo.findById(req.empleadoId())
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));

        // Busca si ya existe registro ese día; si no, crea uno nuevo
        Asistencia asistencia = asistenciaRepo
                .findByEmpleadoIdAndFecha(req.empleadoId(), req.fecha())
                .orElse(new Asistencia());

        asistencia.setEmpleado(empleado);
        asistencia.setFecha(req.fecha());
        asistencia.setEstatus(req.estatus());
        asistencia.setHoraEntrada(req.horaEntrada());
        asistencia.setMetodoRegistro(req.metodoRegistro() != null ? req.metodoRegistro() : "MANUAL");

        return asistenciaRepo.save(asistencia);
    }

    @Transactional
    public Asistencia registrarPorQr(Long empleadoId) {
        LocalDate hoy = LocalDate.now();
        LocalTime ahora = LocalTime.now();

        // Evita duplicar si el empleado vuelve a pasar el QR el mismo día
        return asistenciaRepo.findByEmpleadoIdAndFecha(empleadoId, hoy)
                .orElseGet(() -> {
                    Employee empleado = empleadoRepo.findById(empleadoId)
                            .orElseThrow(() -> new RuntimeException("Código QR inválido: empleado no existe"));

                    // Ejemplo: si llega después de las 09:10 se marca RETARDO
                    EstatusAsistencia estatus = ahora.isAfter(LocalTime.of(9, 10))
                            ? EstatusAsistencia.RETARDO
                            : EstatusAsistencia.PRESENTE;

                    Asistencia nueva = new Asistencia();
                    nueva.setEmpleado(empleado);
                    nueva.setFecha(hoy);
                    nueva.setHoraEntrada(ahora);
                    nueva.setEstatus(estatus);
                    nueva.setMetodoRegistro("QR");

                    return asistenciaRepo.save(nueva);
                });
    }
}
