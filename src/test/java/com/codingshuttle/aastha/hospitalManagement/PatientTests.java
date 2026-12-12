
package com.codingshuttle.aastha.hospitalManagement;

import com.codingshuttle.aastha.hospitalManagement.entity.Patient;
import com.codingshuttle.aastha.hospitalManagement.repository.PatientRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

@SpringBootTest
public class PatientTests {

    @Autowired
    private PatientRepository patientRepository;

    @Test
    public void testPatientRepository() {

        Page<Patient> patientList =
                patientRepository.findAllPatients(PageRequest.of(0, 3, Sort.by("name")));

        for (Patient patient : patientList.getContent()) {
            System.out.println(patient);
        }

        System.out.println("Total Records: " + patientList.getTotalElements());
        System.out.println("Total Data/Page: " + patientList.getTotalPages());
    }

    @Test
    public void testUpdatePatientName() {

        int rowsUpdated =
                patientRepository.updateNameWithId("Aastha", 1L);

        System.out.println("Rows Updated: " + rowsUpdated);
    }
}
