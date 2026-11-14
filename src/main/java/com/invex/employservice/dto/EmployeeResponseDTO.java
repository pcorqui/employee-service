package com.invex.employservice.dto;


import com.invex.employservice.constanst.AppConstants;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
public record EmployeeResponseDTO (
    Long id,
    String firstName,
    String middleName,
    String lastName,
    String secondLastName,
    Integer age,
    String gender,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = AppConstants.DATE_FORMAT)
    LocalDate birthDate,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
    LocalDateTime createdAt,

    Boolean active
){}
