
package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.DAO.EnrollmentDAO;
import com.example.demo.Model.EnrollmentEntity;

@Service
public class EnrollmentService {

    private final EnrollmentDAO dao;

    public EnrollmentService(EnrollmentDAO dao) {
        this.dao = dao;
    }

    private void validatePayment(EnrollmentEntity enrollment) {

        Double fee = enrollment.getCourseFee();
        Double paid = enrollment.getAmountPaid() == null
                ? 0.0
                : enrollment.getAmountPaid();

        if (fee == null || fee < 0) {
            throw new IllegalArgumentException(
                    "Course fee must be zero or greater");
        }

        if (paid < 0) {
            throw new IllegalArgumentException(
                    "Amount paid cannot be negative");
        }

        if (paid > fee) {
            throw new IllegalArgumentException(
                    "Amount paid cannot exceed course fee");
        }

        enrollment.setAmountPaid(paid);
    }

    private void validateDuplicate(EnrollmentEntity enrollment) {

        if (dao.isDuplicate(
                enrollment.getEmail(),
                enrollment.getCourseName())) {

            throw new IllegalArgumentException(
                    "Student is already enrolled in this course");
        }
    }

    @Transactional
    public EnrollmentEntity addEnrollment(
            EnrollmentEntity enrollment) {

        validatePayment(enrollment);
        validateDuplicate(enrollment);

        return dao.saveEnrollment(enrollment);
    }

    public List<EnrollmentEntity> getAllEnrollments() {
        return dao.getAllEnrollments();
    }

    public EnrollmentEntity getEnrollmentById(int id) {
        return dao.getEnrollmentById(id);
    }

    @Transactional
    public EnrollmentEntity updateEnrollment(
            int id, EnrollmentEntity enrollment) {

        validatePayment(enrollment);

        dao.getEnrollmentById(id);

        if (dao.isDuplicateForOtherEnrollment(
                enrollment.getEmail(),
                enrollment.getCourseName(),
                id)) {

            throw new IllegalArgumentException(
                    "Another enrollment already exists for this student and course");
        }

        return dao.updateEnrollment(id, enrollment);
    }

    @Transactional
    public void deleteEnrollment(int id) {
        dao.deleteEnrollment(id);
    }

    public List<EnrollmentEntity> searchByCourse(String courseName) {
        return dao.searchByCourse(courseName);
    }

    public List<EnrollmentEntity> searchByEmail(String email) {
        return dao.searchByEmail(email);
    }

    public List<EnrollmentEntity> searchByStatus(String status) {
        return dao.searchByStatus(status.toUpperCase());
    }

    public List<EnrollmentEntity> getPendingFees() {
        return dao.getPendingFees();
    }
}