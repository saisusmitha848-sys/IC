package com.example.demo.Service;

import com.example.demo.DAO.DAO;
import com.example.demo.Repository.Students;

@org.springframework.stereotype.Service
public class Service {
    private final DAO dao;

    public Service(DAO dao){
        this.dao = dao;
    }

    public Students addStudent(Students student) {
        return dao.getStudent(student);
    }


    
}
