package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.DAO.PatientDAO;
import com.example.demo.Model.PatientEntity;

@Service
public class PatientService {

    private final PatientDAO dao;

    public PatientService(PatientDAO dao) {
        this.dao = dao;
    }

    public PatientEntity addPatient(PatientEntity patient) {
        return dao.savePatient(patient);
    }

    public List<PatientEntity> getAllPatients() {
        return dao.getAllPatients();
    }

    public PatientEntity getPatientById(int id) {
        return dao.getPatientById(id);
    }

    public void deletePatient(int id) {
        dao.deletePatient(id);
    }

    public PatientEntity updatePatient(int id, PatientEntity patient) {
        return dao.updatePatient(id, patient);
    }

    public List<PatientEntity> getByDoctor(String doctorName) {
        return dao.getByDoctor(doctorName);
    }

    public List<PatientEntity> getByDisease(String disease) {
        return dao.getByDisease(disease);
    }

    public List<PatientEntity> getByStatus(String status) {
        return dao.getByStatus(status);
    }

    public List<PatientEntity> getByAge(int age) {
        return dao.getByAge(age);
    }

}