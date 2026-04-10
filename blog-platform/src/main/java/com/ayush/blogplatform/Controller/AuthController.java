package com.ayush.blogplatform.Controller;

import com.ayush.blogplatform.DTO.LoginRequest;
import com.ayush.blogplatform.Model.User;
import com.ayush.blogplatform.Service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AuthService authService;
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody @Valid User user){
        System.out.println("\n=== AUTH CONTROLLER REGISTER ===");
        System.out.println("Request received for: " + user.getUsername());

        String result = authService.register(user);

        System.out.println("Got result from service: '" + result + "'");
        System.out.println("Result is null? " + (result == null));
        System.out.println("Result is empty? " + (result != null && result.isEmpty()));
        System.out.println("Result length: " + (result != null ? result.length() : "null"));

        ResponseEntity<String> response = ResponseEntity.status(HttpStatus.CREATED).body(result);

        System.out.println("Response status: " + response.getStatusCode());
        System.out.println("Response body: '" + response.getBody() + "'");
        System.out.println("=== RETURNING RESPONSE ===\n");

        return response;
    }
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody @Valid LoginRequest loginRequest){
        System.out.println("=== AuthController Login ===");
        System.out.println("Request received - Username: " + loginRequest.getUsername());

        String username = loginRequest.getUsername();
        String password = loginRequest.getPassword();

        String token = authService.login(username, password);

        System.out.println("Token from service: " + token);
        System.out.println("Token length: " + (token != null ? token.length() : "null"));
        System.out.println("Returning response...");

        return ResponseEntity.ok(token);
    }
    @GetMapping("/test")
    public String test() {
        System.out.println("TEST ENDPOINT HIT!");
        return "Backend is working!";
    }
}
