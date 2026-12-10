package com.invex.employservice.dto;

import com.invex.employservice.enums.EstatusAsistencia;

import java.time.LocalDate;
import java.time.LocalTime;

public record AsistenciaRequest(
        Long empleadoId,
        LocalDate fecha,
        LocalTime horaEntrada,
        EstatusAsistencia estatus,
        String metodoRegistro // "MANUAL" o "QR"
) {}
