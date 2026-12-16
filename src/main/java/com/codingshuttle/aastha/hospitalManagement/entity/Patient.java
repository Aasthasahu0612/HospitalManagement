package com.codingshuttle.aastha.hospitalManagement.entity;

import jakarta.persistence.*;
import lombok.ToString;

import java.time.LocalDate;
import java.util.List;

@Entity
@ToString
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @ToString.Exclude
    private LocalDate birthDate;
    private String email;
    private String gender;
    @OneToOne
    @JoinColumn(name = "patient_insurance_id",nullable = false)
    private Insurance insurance;

    @OneToMany(mappedBy = "patient")
    private List<Appointment> appointments;
}
