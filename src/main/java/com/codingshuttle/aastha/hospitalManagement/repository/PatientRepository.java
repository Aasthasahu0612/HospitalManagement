package com.codingshuttle.aastha.hospitalManagement.repository;

import com.codingshuttle.aastha.hospitalManagement.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface PatientRepository extends JpaRepository<Patient,Long> {
//    Patient findByName(String name);
    List<Patient> findByBirthDateOrEmail(LocalDate birthDate, String email);
@Query("Select p from Patient p where p.name=?1")
    List<Patient> findByName(@Param("name") String name);

@Query("Select p.gender from Patient p group by p.gender")
<GenderType>
    List<Object[]> countEachGenderGroup(@Param("gender") GenderType genderType);

@Query(value="select * from patient",nativeQuery = true)
    List<Patient> findAllPatient();

@Modifying
@Query("UPDATE Patient p SET p.name=:name")
    int updateNameWithId(@Param("name") String name,@Param("id") Long id);




}
