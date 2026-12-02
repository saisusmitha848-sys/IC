package com.example.demo.Service;

import java.util.List;
import java.util.Objects;

import com.example.demo.DAO.EmployeeDAO;
import com.example.demo.Entity.Employee;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private final EmployeeDAO dao;

    public EmployeeService(EmployeeDAO dao) {
        this.dao = dao;
    }

    public Employee addEmployee(Employee employee) {
        if (dao.existsByEmail(employee.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        return dao.save(employee);
    }

    public List<Employee> getAllEmployees() {
        return dao.findAll();
    }

    public Employee getEmployeeById(int id) {
        return dao.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    public Employee updateEmployee(int id, Employee employee) {
        Employee existing = getEmployeeById(id);

        if (!Objects.equals(existing.getEmail(), employee.getEmail())
                && dao.existsByEmail(employee.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        employee.setId(id);
        return dao.save(employee);
    }

    public String deleteEmployee(int id) {
        getEmployeeById(id);
        dao.deleteById(id);
        return "Employee deleted successfully";
    }

    public List<Employee> getByDepartment(String department) {
        return dao.findByDepartment(department);
    }

    public List<Employee> getByDesignation(String designation) {
        return dao.findByDesignation(designation);
    }

    public List<Employee> getBySalary(double amount) {
        return dao.findBySalaryGreaterThan(amount);
    }
}
