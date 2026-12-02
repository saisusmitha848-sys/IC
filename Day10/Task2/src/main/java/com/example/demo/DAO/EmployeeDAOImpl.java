package com.example.demo.DAO;

import com.example.demo.Entity.Employee;
import com.example.demo.Repository.EmployeeRepository;

import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeDAOImpl implements EmployeeDAO {

    private final EmployeeRepository repository;

    public EmployeeDAOImpl(EmployeeRepository repository) {
        this.repository = repository;
    }

    @Override
    public Employee save(Employee employee) {
        return repository.save(employee);
    }

    @Override
    public List<Employee> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<Employee> findById(int id) {
        return repository.findById(id);
    }

    @Override
    public void deleteById(int id) {
        repository.deleteById(id);
    }

    @Override
    public List<Employee> findByDepartment(String department) {
        return repository.findByDepartment(department);
    }

    @Override
    public List<Employee> findByDesignation(String designation) {
        return repository.findByDesignation(designation);
    }

    @Override
    public List<Employee> findBySalaryGreaterThan(double amount) {
        return repository.findBySalaryGreaterThan(amount);
    }

    @Override
    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }
}
