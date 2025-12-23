package com.example.springbootjpa.controller;

import com.example.springbootjpa.model.User;
import com.example.springbootjpa.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;

    }

    @PostMapping
    public String createUser(@RequestBody User user){
        userService.addUser(user);
        return "User saved successfully";

    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

}
