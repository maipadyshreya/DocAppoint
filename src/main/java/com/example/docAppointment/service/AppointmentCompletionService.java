package com.example.docAppointment.service;

import com.example.docAppointment.repository.AppointmentRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class AppointmentCompletionService {

    private final AppointmentRepo appointmentRepo;

    @Scheduled(fixedDelay = 60000)
    @Transactional
    public void completeEndedAppointments() {

        int updated = appointmentRepo.completeEndedAppointments();

        if (updated > 0) {
            log.info("Marked {} appointments as COMPLETED", updated);
        }
    }
}
