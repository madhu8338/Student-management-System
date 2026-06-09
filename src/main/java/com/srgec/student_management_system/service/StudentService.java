package com.srgec.student_management_system.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.srgec.student_management_system.Model.Student;
import com.srgec.student_management_system.repository.StudentRepository;


@Service
public class StudentService {
    private final StudentRepository repository;
    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }
    List<Student> students = new ArrayList<>();

    public List<Student> getAllStudents() {
        return students;
    }

    public Student addStudent(Student student) {
        students.add(student);
        return student;
    } 

    public String deleteStudent(int id){
        students.removeIf(student -> student.getId()== id);
        return "Student with id" + id + "deleted sucessfully.";
    }
    
    public Student updateStudent(int id,Student updateStudent){
        for(Student student:students){
            if(student.getId()==id){
                student.setName(updateStudent.getName());
                student.setRollnumber(updateStudent.getRollnumber());
                student.setMail(updateStudent.getMail());
                return student;
            }
        }
        return null;
    }

}
