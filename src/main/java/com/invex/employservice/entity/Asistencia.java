package com.invex.employservice.entity;

import com.invex.employservice.enums.EstatusAsistencia;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "asistencias", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"empleado_id", "fecha"})
})
@Getter
@Setter
public class Asistencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id", nullable = false)
    private Employee empleado;

    @Column(nullable = false)
    private LocalDate fecha;

    private LocalTime horaEntrada;
    private LocalTime horaSalida;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstatusAsistencia estatus;

    private String metodoRegistro; // "MANUAL" o "QR"

    // Getters y Setters
}