package com.example.demo.DAO;

import com.example.demo.Entity.Student;
import java.util.List;
import java.util.Optional;

public interface StudentDAO {

    Student save(Student student);

    List<Student> findAll();

    Optional<Student> findById(int id);

    void deleteById(int id);

    List<Student> findByDepartment(String department);

    List<Student> findByFeeStatus(String status);

    boolean existsByEmail(String email);
}