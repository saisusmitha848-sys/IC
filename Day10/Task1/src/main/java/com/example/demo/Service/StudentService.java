package com.example.demo.Service;

import com.example.demo.DAO.StudentDAO;
import com.example.demo.Entity.Student;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    private final StudentDAO dao;

    public StudentService(StudentDAO dao) {
        this.dao = dao;
    }

    public Student addStudent(Student student) {
        if (dao.existsByEmail(student.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        return dao.save(student);
    }

    public List<Student> getAllStudents() {
        return dao.findAll();
    }

    public Student getStudentById(int id) {
        return dao.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student not found"));
    }

    public Student updateStudent(int id, Student student) {
        Student old = getStudentById(id);

        if (!old.getEmail().equals(student.getEmail())
                && dao.existsByEmail(student.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        student.setId(id);
        return dao.save(student);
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
