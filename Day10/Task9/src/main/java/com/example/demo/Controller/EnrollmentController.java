
package com.example.demo.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.example.demo.Model.EnrollmentEntity;
import com.example.demo.Service.EnrollmentService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    private final EnrollmentService service;

    public EnrollmentController(EnrollmentService service) {
        this.service = service;
    }

    // POST - Enroll student
    @PostMapping
    public EnrollmentEntity addEnrollment(
            @Valid @RequestBody EnrollmentEntity enrollment) {

        return service.addEnrollment(enrollment);
    }

    // GET - Retrieve all enrollments
    @GetMapping
    public List<EnrollmentEntity> getAllEnrollments() {
        return service.getAllEnrollments();
    }

    // GET - Retrieve enrollment by ID
    @GetMapping("/{id}")
    public EnrollmentEntity getEnrollmentById(
            @PathVariable int id) {

        return service.getEnrollmentById(id);
    }

    // PUT - Update enrollment
    @PutMapping("/{id}")
    public EnrollmentEntity updateEnrollment(
            @PathVariable int id,
            @Valid @RequestBody EnrollmentEntity enrollment) {

        return service.updateEnrollment(id, enrollment);
    }

    // DELETE - Delete enrollment
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEnrollment(
            @PathVariable int id) {

        service.deleteEnrollment(id);

        return ResponseEntity.ok(
                "Enrollment deleted successfully");
    }

    // GET - Search by course name
    @GetMapping("/course/{courseName}")
    public List<EnrollmentEntity> searchByCourse(
            @PathVariable String courseName) {

        return service.searchByCourse(courseName);
    }

    // GET - Search by student email
    @GetMapping("/student/{email}")
    public List<EnrollmentEntity> searchByEmail(
            @PathVariable String email) {

        return service.searchByEmail(email);
    }

    // GET - Search by enrollment status
    @GetMapping("/status/{status}")
    public List<EnrollmentEntity> searchByStatus(
            @PathVariable String status) {

        return service.searchByStatus(status);
    }

    // GET - Retrieve enrollments with pending fees
    @GetMapping("/pending-fees")
    public List<EnrollmentEntity> getPendingFees() {
        return service.getPendingFees();
    }

    // Handle invalid input
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleBadRequest(
            IllegalArgumentException e) {

        return ResponseEntity.badRequest().body(e.getMessage());
    }

    // Handle missing enrollment
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleNotFound(
            RuntimeException e) {

        return ResponseEntity.status(404).body(e.getMessage());
    }
}