package com.example.demosecurity.service;

import com.example.demosecurity.entity.User;
import com.example.demosecurity.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService
{

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;


    public User registerUser(User user)
    {

        user.setPassword(passwordEncoder.encode(user.getPassword()));


        if(user.getRole() == null)
        {
            user.setRole("ROLE_USER");
        }


        return userRepository.save(user);
    }


    public String loginUser(String email, String password)
    {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, password)
        );


        return jwtService.generateToken(email);
    }
}

