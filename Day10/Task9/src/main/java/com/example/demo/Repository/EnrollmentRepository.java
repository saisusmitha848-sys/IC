
package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.Model.EnrollmentEntity;

@Repository
public interface EnrollmentRepository
        extends JpaRepository<EnrollmentEntity, Integer> {

    List<EnrollmentEntity> findByCourseNameContainingIgnoreCase(
            String courseName);

    List<EnrollmentEntity> findByEmailIgnoreCase(String email);

    List<EnrollmentEntity> findByEnrollmentStatusIgnoreCase(
            String status);

    boolean existsByEmailIgnoreCaseAndCourseNameIgnoreCase(
            String email, String courseName);

    boolean existsByEmailIgnoreCaseAndCourseNameIgnoreCaseAndIdNot(
            String email, String courseName, int id);

    @Query("""
            SELECT e FROM EnrollmentEntity e
            WHERE COALESCE(e.amountPaid, 0) < e.courseFee
            """)
    List<EnrollmentEntity> findPendingFees();
}