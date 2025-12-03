package com.assessment.dto;

import java.time.LocalDateTime;

import com.assessment.enums.AppointmentType;

import lombok.Data;

@Data
public class AppointmentRequestDTO {

    private Long doctorId;
    private String patientName;
    private LocalDateTime startTime;
    private AppointmentType type;
}