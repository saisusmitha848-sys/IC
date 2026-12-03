
package com.example.demo.DAO;

import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.Model.StudentEntity;
import com.example.demo.Repository.StudentRepository;

@Component
public class StudentDAO {

    private final StudentRepository repository;

    public StudentDAO(StudentRepository repository) {
        this.repository = repository;
    }

    public StudentEntity saveStudent(StudentEntity product) {
        return repository.save(product);
    }

    public List<StudentEntity> getAllStudents() {
        return repository.findAll();
    }

    public StudentEntity getStudentById(int id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Product not found"));
    }

    public void deleteStudent(int id) {
        StudentEntity product = getStudentById(id);
        repository.delete(product);
    }

    public StudentEntity updateStudent(int id, StudentEntity product) {

        StudentEntity old = getStudentById(id);

        old.setProductName(product.getProductName());
        old.setCategory(product.getCategory());
        old.setBrand(product.getBrand());
        old.setPrice(product.getPrice());
        old.setQuantity(product.getQuantity());
        old.setSupplierName(product.getSupplierName());

        return repository.save(old);
    }

    public List<StudentEntity> getByCategory(String category) {
        return repository.findByCategoryIgnoreCase(category);
    }

    public List<StudentEntity> getByBrand(String brand) {
        return repository.findByBrandIgnoreCase(brand);
    }

    public List<StudentEntity> getLowStock(int quantity) {
        return repository.findByQuantityLessThan(quantity);
    }

    public List<StudentEntity> getAvailable() {
        return repository.findByAvailabilityTrue();
    }
}
