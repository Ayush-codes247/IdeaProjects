package com.ayush.blogplatform.Service;

import com.ayush.blogplatform.Model.User;
import com.ayush.blogplatform.Repository.UserRepository;
import com.ayush.blogplatform.Security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.management.remote.JMXAuthenticator;
import javax.security.auth.Subject;

@Service
public class AuthService {
    private UserRepository userRepository;
    private JwtUtil jwtUtil;
    private PasswordEncoder passwordEncoder;
    private AuthenticationManager authManager;

    @Autowired
    public AuthService(UserRepository userRepository, JwtUtil jwtUtil, PasswordEncoder passwordEncoder, AuthenticationManager authManager) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
        this.authManager = authManager;
    }

    public String register(User user) {
        System.out.println("=== AUTH SERVICE REGISTER START ===");
        System.out.println("Username: " + user.getUsername());
        System.out.println("Email: " + user.getEmail());

        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            String msg = "Username is already taken!";
            System.out.println("Returning: " + msg);
            return msg;
        }

        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            String msg = "Email is already taken!";
            System.out.println("Returning: " + msg);
            return msg;
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User savedUser = userRepository.save(user);

        System.out.println("User saved with ID: " + savedUser.getId());

        String successMessage = "User registered successfully!";
        System.out.println("About to return: '" + successMessage + "'");
        System.out.println("Message length: " + successMessage.length());

        return successMessage;
    }

    public String login(String username, String password) {
        System.out.println("=== LOGIN ATTEMPT ===");
        System.out.println("Username: " + username);
        System.out.println("Password length: " + password.length());

        try {
            UsernamePasswordAuthenticationToken authToken =
                    new UsernamePasswordAuthenticationToken(username, password);

            JMXAuthenticator authenticationManager = new JMXAuthenticator() {
                public Subject authenticate(Object credentials) {
                    return null;
                }
            };
            authenticationManager.authenticate(authToken);

            System.out.println("Authentication successful!");
            String token = jwtUtil.generateToken(username);
            System.out.println("Generated token: " + token.substring(0, 20) + "...");
            return token;

        } catch (Exception e) {
            System.out.println("Authentication failed: " + e.getMessage());
            throw e;
        }
    }
}
