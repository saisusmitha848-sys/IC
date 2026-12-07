
package com.example.demo.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.Model.EnrollmentEntity;
import com.example.demo.Repository.EnrollmentRepository;

@Component
public class EnrollmentDAO {

    private final EnrollmentRepository repository;

    public EnrollmentDAO(EnrollmentRepository repository) {
        this.repository = repository;
    }

    public EnrollmentEntity saveEnrollment(EnrollmentEntity enrollment) {
        return repository.save(enrollment);
    }

    public List<EnrollmentEntity> getAllEnrollments() {
        return repository.findAll();
    }

    public EnrollmentEntity getEnrollmentById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found with ID: " + id));
    }

    public void deleteEnrollment(int id) {
        EnrollmentEntity enrollment = getEnrollmentById(id);
        repository.delete(enrollment);
    }

    public EnrollmentEntity updateEnrollment(
            int id, EnrollmentEntity enrollment) {

        EnrollmentEntity old = getEnrollmentById(id);

        old.setStudentName(enrollment.getStudentName());
        old.setEmail(enrollment.getEmail());
        old.setCourseName(enrollment.getCourseName());
        old.setTrainerName(enrollment.getTrainerName());
        old.setCourseFee(enrollment.getCourseFee());
        old.setAmountPaid(enrollment.getAmountPaid());
        old.setEnrollmentDate(enrollment.getEnrollmentDate());
        old.setEnrollmentStatus(enrollment.getEnrollmentStatus());

        return repository.save(old);
    }

    public List<EnrollmentEntity> searchByCourse(String courseName) {
        return repository.findByCourseNameContainingIgnoreCase(courseName);
    }

    public List<EnrollmentEntity> searchByEmail(String email) {
        return repository.findByEmailIgnoreCase(email);
    }

    public List<EnrollmentEntity> searchByStatus(String status) {
        return repository.findByEnrollmentStatusIgnoreCase(status);
    }

    public List<EnrollmentEntity> getPendingFees() {
        return repository.findPendingFees();
    }

    public boolean isDuplicate(String email, String courseName) {
        return repository.existsByEmailIgnoreCaseAndCourseNameIgnoreCase(
                email, courseName);
    }

    public boolean isDuplicateForOtherEnrollment(
            String email, String courseName, int id) {
        return repository.existsByEmailIgnoreCaseAndCourseNameIgnoreCaseAndIdNot(
                email, courseName, id);
    }
}