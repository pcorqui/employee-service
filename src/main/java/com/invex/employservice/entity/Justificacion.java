package com.invex.employservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "justificaciones")
@Getter
@Setter
public class Justificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empleado_id", nullable = false)
    private Employee empleado;

    @OneToOne
    @JoinColumn(name = "asistencia_id")
    private Asistencia asistencia;

    @Column(nullable = false)
    private LocalDate fechaInicio;

    @Column(nullable = false)
    private LocalDate fechaFin;

    @Column(nullable = false)
    private String motivo;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    private String documentoUrl;

    private String estatusAprobacion = "PENDIENTE"; // PENDIENTE, APROBADA, RECHAZADA

    private LocalDateTime fechaSolicitud = LocalDateTime.now();

    // Getters y Setters
}
