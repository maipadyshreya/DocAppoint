package com.example.docAppointment.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@AllArgsConstructor
public class AppointmentSlot implements Serializable {
    private static final long serialVersionUID = 1L;
    private int availId;
    private int doctorId;
    private String doctorName;
    private String specialty;
    private LocalDate appointmentDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private BigDecimal price;

    public AppointmentSlot(
            int availId,
            int doctorId,
            String doctorName,
            String specialty,
            LocalDate appointmentDate,
            LocalTime startTime,
            LocalTime endTime
    ) {
        this(availId, doctorId, doctorName, specialty,
                appointmentDate, startTime, endTime, null);
    }
}
