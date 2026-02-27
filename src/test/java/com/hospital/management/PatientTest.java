package com.hospital.management;

import com.hospital.management.entity.Insurance;
import com.hospital.management.entity.Patient;
import com.hospital.management.repository.PatientRepository;
import com.hospital.management.service.AppointmentService;
import com.hospital.management.service.InsurenceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class PatientTest {

   @Autowired
   private PatientRepository patientRepository;

    @Autowired
    private InsurenceService insurenceService;

    @Autowired
    private AppointmentService appointmentService;

    @Test
    public void testPatientRepository(){
        List<Patient> patientList =  patientRepository.findAll();
        System.out.println(patientList);
    }

    @Test
    public void testInsurence() {
        Insurance insurance = Insurance.builder()
                .policyNumber("HDFC_1234")
                .provider("HDFC")
                .validUntil(LocalDate.of(2030, 12,12))
                .build();
        Patient patient = insurenceService.assignInsuranceToPatient(insurance, 1L);
        System.out.println(patient);
    }

    @Test
    public void testSetInsurenceNull(){
        appointmentService.disAssociateFromPatient(1L);
    }

    @Test
    public void deletePatient(){
        appointmentService.deletePatient(2L);
    }
}
