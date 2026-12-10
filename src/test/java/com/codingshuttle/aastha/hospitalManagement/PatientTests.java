package com.codingshuttle.aastha.hospitalManagement;

import com.codingshuttle.aastha.hospitalManagement.entity.Patient;
import com.codingshuttle.aastha.hospitalManagement.repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class PatientTests {
    @Autowired
    private PatientRepository patientRepository;
    @Test
    public void testPatientRepository(){
        List<Patient> patientList=patientRepository.findByBirthDateOrEmail(LocalDate.of(2002,12,6),"aastha@gmail.com");

         System.out.println(patientList);
    }
}
