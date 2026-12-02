package com.example.demo.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.Repository.Repository;
import com.example.demo.Repository.Students;

@Component

public class DAO {
    private final Repository repository;
    public DAO(Repository repository){
        this.repository=repository;
    }

public Students saveStudent(Students student){
    return repository.save(student);
}

public List<Students> getAllStudents(){
    return repository.findAll();
}

public void getStudent(int id){
    repository.getReferenceById(id);
}

public Students updateStudent(int id, Students student){
    Students oldData=repository.findById(id).orElseThrow();

    oldData.setName(student.getStudent_name());
    oldData.setemail(student.getEmail());
    oldData.setNumber(student.getPhone_number());
    oldData.setDepartment(student.getdepartment());
    oldData.setYear(student.getyear());
    oldData.setAddDate(student.getadmission_date());
    oldData.setName(student.getfee_status());

    return repository.save(oldData);

}

}