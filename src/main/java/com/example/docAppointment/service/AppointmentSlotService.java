package com.example.docAppointment.service;

import com.example.docAppointment.dto.AppointmentSlot;
import com.example.docAppointment.dto.PatientAppointment;
import com.example.docAppointment.repository.AppointmentSlotRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AppointmentSlotService {

    private final AppointmentSlotRepo appointmentSlotRepo;

    @Cacheable("availableSlots")

    public List<AppointmentSlot> getAvailableByDoctor(int doctorId) {
        return appointmentSlotRepo.findAvailableByDoctor(doctorId);
    }


    public List<AppointmentSlot> getAppointmentByUser(int userId) {
        return appointmentSlotRepo.getAppointmentByUser(userId);
    }


    public List<PatientAppointment> getPatientAppointments(int userId) {
        return appointmentSlotRepo.findPatientAppointments(userId);
    }

    @Cacheable("availableSlots")
    public List<AppointmentSlot> searchAvailableSlots(
            Integer doctorId,
            Integer serviceId,
            LocalDate date,
            int page,
            int size
    ) {


        if (page < 0 || size < 1 || size > 100) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid pagination parameters"
            );
        }


        int offset;

        try {
            offset = Math.multiplyExact(page, size);
        } catch (ArithmeticException e) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Page number is too large"
            );
        }


        return appointmentSlotRepo.searchAvailableSlots(
                doctorId,
                serviceId,
                date,
                size,
                offset
        );

    }
    public List<Map<String, Object>> getAllDoctors() {
        return appointmentSlotRepo.getAllDoctors();
    }

    public List<Map<String, Object>> getAllServices() {
        return appointmentSlotRepo.getAllServices();
    }
}
