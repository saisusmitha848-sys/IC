package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Model.PatientEntity;

public interface PatientRepository extends JpaRepository<PatientEntity, Integer> {

    // Search patients by doctor name
    List<PatientEntity> findByDoctorName(String doctorName);

    // Search patients by disease
    List<PatientEntity> findByDisease(String disease);

    // Search patients by status
    List<PatientEntity> findByPatientStatus(String patientStatus);

    // Search patients above a particular age
    List<PatientEntity> findByAgeGreaterThan(int age);

}