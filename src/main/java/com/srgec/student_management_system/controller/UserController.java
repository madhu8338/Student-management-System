package com.srgec.student_management_system.controller;

import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.srgec.student_management_system.Model.User;
import com.srgec.student_management_system.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
public class UserController {
    @Autowired
    private UserService service;
    @GetMapping("/users")
        public List<User> getAllUsers(){
        return service.getAllUsers();
    }   
@PostMapping("/users")
public User createuUser(@RequestBody User user){
    return service.createUser(user);
}
@DeleteMapping("/users/(id)")
public String deleteUser(@PathVariable int id){
    service.deleteUser(id);
    return "User deleted successful";
}
@PutMapping("users/{id}")
public User updatUser(@PathVariable int id, @RequestBody User user) {
    return service.updateUser(id,user);
}
}
