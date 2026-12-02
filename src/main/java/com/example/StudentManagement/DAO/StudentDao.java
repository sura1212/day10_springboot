package com.example.StudentManagement.DAO;
import java.util.*;

import org.springframework.stereotype.Component;

import com.example.StudentManagement.Model.StudentEntity;
import com.example.StudentManagement.Reponsitory.StudentReponsitoty;

@Component 
public class StudentDao {
    public StudentReponsitoty reponsitoty;
    public  StudentDao(StudentReponsitoty reponsitoty){
        this.reponsitoty=reponsitoty;
    }
    public  StudentEntity Add(StudentEntity student){
        return reponsitoty.save(student);
        
    }
    public List<StudentEntity> getAll(){
        return reponsitoty.findAll();
    }
    public  StudentEntity getById(int id){
        return reponsitoty.findById(id).get();
    }
     /* 
    public StudentEntity updataById(int id ,String Student){
        StudentEntity olddate=reponsitoty.findById(id).orElseThrow();
        olddate.setName(Student.getName());
    }*/
   public  void delete(int id){
    reponsitoty.deleteById(id);
   }

    
}
