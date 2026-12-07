package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.PatientEntity;
import com.example.demo.Service.PatientService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/patients")
public class PatientController {

    public final PatientService service;

    public PatientController(PatientService service) {
        this.service = service;
    }

    // Add a new patient
    @PostMapping
    public PatientEntity addPatient(@RequestBody PatientEntity patient) {
        return service.addPatient(patient);
    }

    // Get all patients
    @GetMapping
    public List<PatientEntity> getPatients() {
        return service.getAllPatients();
    }

    // Get patient by ID
    @GetMapping("/{id}")
    public PatientEntity getById(@PathVariable int id) {
        return service.getPatientById(id);
    }

    // Delete patient by ID
    @DeleteMapping("/{id}")
    public String deletePatient(@PathVariable int id) {
        try {
            service.deletePatient(id);
            return "Patient deleted successfully!!!";
        }
        catch (Exception e) {
            return "Error!!!";
        }
    }

    // Update patient details
    @PutMapping("/{id}")
    public PatientEntity updatePatient(
            @PathVariable int id,
            @RequestBody PatientEntity patient) {

        return service.updatePatient(id, patient);
    }

    // Search patients by doctor
    @GetMapping("/doctor/{doctorName}")
    public List<PatientEntity> getByDoctor(
            @PathVariable String doctorName) {

        return service.getByDoctor(doctorName);
    }

    // Search patients by disease
    @GetMapping("/disease/{disease}")
    public List<PatientEntity> getByDisease(
            @PathVariable String disease) {

        return service.getByDisease(disease);
    }

    // Search patients by status
    @GetMapping("/status/{status}")
    public List<PatientEntity> getByStatus(
            @PathVariable String status) {

        return service.getByStatus(status);
    }

    // Search patients above a particular age
    @GetMapping("/age/above/{age}")
    public List<PatientEntity> getByAge(
            @PathVariable int age) {

        return service.getByAge(age);
    }

}
