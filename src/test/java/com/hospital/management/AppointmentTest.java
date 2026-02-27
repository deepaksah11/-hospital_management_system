package com.hospital.management;

import com.hospital.management.entity.Appointment;
import com.hospital.management.service.AppointmentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

@SpringBootTest
public class AppointmentTest {
    @Autowired
    private AppointmentService  appointmentService;

    @Test
    public void testAppointment(){
        Appointment appointment = Appointment.builder()
                .appointment(LocalDateTime.of(2026, 02, 23, 11,0))
                .reason("Ortho")
                .build();
        appointmentService.assignAppointment(appointment, 2L, 1L);
        System.out.println(appointment);
    }

    @Test
    public void testReAssignAppointement(){
        appointmentService.reAssignAppointment(2L, 2L);
    }
}
