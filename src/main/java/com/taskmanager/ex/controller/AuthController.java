package com.taskmanager.ex.controller;

import com.taskmanager.ex.dto.LoginRequest;
import com.taskmanager.ex.dto.LoginResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        // TEMP: Accept any login
        return new LoginResponse("dummy-jwt-token");
    }
}
