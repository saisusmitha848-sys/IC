package com.example.demo.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.Model.PatientEntity;
import com.example.demo.Repository.PatientRepository;

@Component
public class PatientDAO {

    private final PatientRepository repository;

    public PatientDAO(PatientRepository repository) {
        this.repository = repository;
    }

    // Insert a new patient
    public PatientEntity savePatient(PatientEntity patient) {

        if (patient.getAge() <= 0) {
            throw new IllegalArgumentException("Invalid patient age");
        }

        if (patient.getPatientName() == null ||
            patient.getPatientName().isBlank()) {
            throw new IllegalArgumentException("Patient name is required");
        }

        return repository.save(patient);
    }

    // Reading all patients
    public List<PatientEntity> getAllPatients() {
        return repository.findAll();
    }

    // Reading patient by ID
    public PatientEntity getPatientById(int id) {
        return repository.findById(id).orElseThrow();
    }

    // Delete patient by ID
    public void deletePatient(int id) {
        repository.deleteById(id);
    }

    // Update patient by ID
    public PatientEntity updatePatient(int id, PatientEntity patient) {

        PatientEntity oldData = repository.findById(id).orElseThrow();

        if (patient.getAge() <= 0) {
            throw new IllegalArgumentException("Invalid patient age");
        }

        oldData.setPatientName(patient.getPatientName());
        oldData.setAge(patient.getAge());
        oldData.setGender(patient.getGender());
        oldData.setPhoneNumber(patient.getPhoneNumber());
        oldData.setDisease(patient.getDisease());
        oldData.setDoctorName(patient.getDoctorName());
        oldData.setAdmissionDate(patient.getAdmissionDate());
        oldData.setRoomNumber(patient.getRoomNumber());
        oldData.setPatientStatus(patient.getPatientStatus());

        return repository.save(oldData);
    }

    // Search by doctor name
    public List<PatientEntity> getByDoctor(String doctorName) {
        return repository.findByDoctorName(doctorName);
    }

    // Search by disease
    public List<PatientEntity> getByDisease(String disease) {
        return repository.findByDisease(disease);
    }

    // Search by patient status
    public List<PatientEntity> getByStatus(String status) {
        return repository.findByPatientStatus(status);
    }

    // Search patients above a particular age
    public List<PatientEntity> getByAge(int age) {
        return repository.findByAgeGreaterThan(age);
    }

}