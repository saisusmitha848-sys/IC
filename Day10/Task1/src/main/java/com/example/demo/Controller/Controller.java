package com.example.demo.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Repository.Students;
import com.example.demo.Service.Service;


@RestController
@RequestMapping("/api")
public class Controller {
     
    public final Service service;
    public Controller(Service service){
        this.service = service;
    }

    @PostMapping("/students")
    public Students addStudent(@RequestBody Students name){
    return service.addStudent(name);
    }

    

    
}
