package com.springbootapplication.invoice.service;

import com.springbootapplication.invoice.Dtos.logindto;
import com.springbootapplication.invoice.model.User;
import com.springbootapplication.invoice.repository.AuthRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final PasswordEncoder passwordEncoder;
    private AuthRepository repository;
    private AuthenticationManager manager;

    public AuthService(AuthRepository repository, PasswordEncoder passwordEncoder, AuthenticationManager manager){
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.manager = manager;
    }

    public User register(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return repository.save(user);
    }

    public String login(logindto login){
        manager.authenticate(new UsernamePasswordAuthenticationToken(
                login.getUsername(), login.getPassword()
        ));
        return "Login Successfull";
    }
}
