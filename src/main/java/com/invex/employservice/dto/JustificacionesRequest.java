package com.invex.employservice.dto;

import java.time.LocalDate;

public record JustificacionesRequest(
        Long empleadoId,
        LocalDate fechaInicio,
        LocalDate fechaFin,
        String motivo,
        String descripcion
) {}
