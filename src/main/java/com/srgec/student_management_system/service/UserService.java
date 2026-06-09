package com.srgec.student_management_system.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.srgec.student_management_system.Model.User;
import com.srgec.student_management_system.repository.UserRepository;


@Service
public class UserService {
    private  final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }
    public List<User>getAllUsers(){
        return repository.findAll();
    }
    public User createUser(User user){
        return repository.save(user);
    }
    public String deleteUser(int id){
        repository.deleteById(id);
            return "User deleted successfully";
            }
    public User updateUser(int id,User user){
        user.setId(id);
        return repository.save(user);   
    }
}