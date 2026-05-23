package com.air.identityservice.controller;

import com.air.identityservice.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

//    @Autowired
//    private JwtUtil jwtUtil;
    @Autowired
    private AuthService authService;
    @PostMapping("/signup")
    public String signup(@RequestBody LoginRequest request) {
        return authService.signup(request.getUsername(), request.getPassword());
    }
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        // validate user (DB / in-memory / etc.)
        return authService.login(request.getUsername(), request.getPassword());
      //  return jwtUtil.generateToken(request.getUsername());
    }
}