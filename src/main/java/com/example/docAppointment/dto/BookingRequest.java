package com.example.docAppointment.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingRequest {
    private int availId;
    private int serviceId;
    private String description;
}
