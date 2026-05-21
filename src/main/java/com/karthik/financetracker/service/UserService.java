package com.karthik.financetracker.service;

import com.karthik.financetracker.dto.LoginRequest;
import com.karthik.financetracker.model.User;
import com.karthik.financetracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtService jwtService;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    // Register
    public User registerUser(User user){
        user.setPassword(encoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    // Login
    public String login(LoginRequest request){

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if(encoder.matches(request.getPassword(), user.getPassword())){
            return jwtService.generateToken(user.getEmail());
        }

        return "Invalid Password";
    }
}