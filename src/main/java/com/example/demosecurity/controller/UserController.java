package com.example.demosecurity.controller;


import com.example.demosecurity.entity.User;
import com.example.demosecurity.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class UserController
{

    @Autowired
    private UserService userService;


    @PostMapping("/register")
    public User registerUser(@RequestBody User user)
    {
        return userService.registerUser(user);
    }


    @PostMapping("/login")
    public String loginUser(@RequestBody User user)
    {
        return userService.loginUser(
                user.getEmail(),
                user.getPassword()
        );
    }


    @GetMapping("/hii")
    public String show()
    {
        return "hello";
    }


    @GetMapping("/user")
    public String userApi()
    {
        return "User API";
    }


    @GetMapping("/admin")
    public String adminApi()
    {
        return "Admin API";
    }
}
