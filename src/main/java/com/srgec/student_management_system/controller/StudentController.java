package com.srgec.student_management_system.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.srgec.student_management_system.Model.Student;
import com.srgec.student_management_system.service.StudentService;


@RestController
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping("/students")
    public List<Student> getAllStudents(){
        return service.getAllStudents();
    
    }
    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student){
        return service.addStudent(student);

    }
    @PutMapping("/students/{id}")
    public Student updateStudent(@RequestBody Student student,@PathVariable int id){
        return service.updateStudent(id,student);
    }
    @DeleteMapping("/students/{id}")
    public String deleteStudent(@PathVariable int id){
        return service.deleteStudent(id);
    }

    }