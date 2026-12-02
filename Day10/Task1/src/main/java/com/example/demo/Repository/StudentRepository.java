package com.example.demo.Repository;

import com.example.demo.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentRepository
        extends JpaRepository<Student, Integer> {

    List<Student> findByDepartment(String department);

    List<Student> findByFeeStatus(String feeStatus);

    boolean existsByEmail(String email);
}
