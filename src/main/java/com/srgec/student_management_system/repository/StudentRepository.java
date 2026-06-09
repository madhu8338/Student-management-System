package com.srgec.student_management_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.srgec.student_management_system.Model.Student;

@Repository
public interface  StudentRepository extends 
JpaRepository<Student, Integer>{
    
}
