package com.example.StudentManagement.Controller;
import java.util.*;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.StudentManagement.Model.StudentEntity;
import com.example.StudentManagement.Service.StudentService;

@RestController 
@RequestMapping("/studentcontroller")
public class StudentController {
    public StudentService service;
    public  StudentController(StudentService service){
        this.service=service;
    }
    @GetMapping("/name")
    public String name(){
        return "pranay";
    }
    @PostMapping("/add")
    public  StudentEntity Add(StudentEntity student){
        return service.Add(student);
    }
    @GetMapping("/getall")
   public List<StudentEntity> getAll(){
    return service.getAll();
     }
     @GetMapping 
     public StudentEntity geyById(int id){
        return  service.getById(id);
     }
     @GetMapping 
     public String delete(int id){
        try {
            service.delete(id);
            return "delete";
        } catch (Exception e) {
            return "error"+e;
        }
     }

    
}
