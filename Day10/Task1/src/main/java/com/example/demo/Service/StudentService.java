package com.example.demo.Service;

import com.example.demo.DAO.StudentDAO;
import com.example.demo.Entity.Student;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Objects;

@Service
public class StudentService {

    private final StudentDAO dao;

    public StudentService(StudentDAO dao) {
        this.dao = dao;
    }

    public Student addStudent(Student student) {
        if (dao.existsByEmail(student.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }
        student.setId(0);
        return dao.save(student);
    }

    public List<Student> getAllStudents() {
        return dao.findAll();
    }

    public Student getStudentById(int id) {
        return dao.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
    }

    public Student updateStudent(int id, Student student) {
        Student old = getStudentById(id);

        if (!Objects.equals(old.getEmail(), student.getEmail())
                && dao.existsByEmail(student.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }

        old.setStudentName(student.getStudentName());
        old.setEmail(student.getEmail());
        old.setPhoneNumber(student.getPhoneNumber());
        old.setDepartment(student.getDepartment());
        old.setYear(student.getYear());
        old.setAdmissionDate(student.getAdmissionDate());
        old.setFeeStatus(student.getFeeStatus());
        return dao.save(old);
    }

    public String deleteStudent(int id) {
        getStudentById(id);
        dao.deleteById(id);
        return "Student deleted successfully";
    }

    public List<Student> getByDepartment(String department) {
        return dao.findByDepartment(department);
    }

    public List<Student> getByFeeStatus(String status) {
        return dao.findByFeeStatus(status);
    }
}
