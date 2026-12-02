package com.example.demo.DAO;

import com.example.demo.Entity.Employee;
import java.util.List;
import java.util.Optional;

public interface EmployeeDAO {

    Employee save(Employee employee);

    List<Employee> findAll();

    Optional<Employee> findById(int id);

    void deleteById(int id);

    List<Employee> findByDepartment(String department);

    List<Employee> findByDesignation(String designation);

    List<Employee> findBySalaryGreaterThan(double amount);

    boolean existsByEmail(String email);
}