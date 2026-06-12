package com.quickbasket.backend.controller;

import com.quickbasket.backend.dto.LoginRequest;
import com.quickbasket.backend.dto.RegisterRequest;
import com.quickbasket.backend.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public String register(
            @RequestBody RegisterRequest request
    ){
        return authService.register(request);
    }
    @PostMapping("/login")
    public String login(
            @RequestBody LoginRequest request
    ){
        return authService.login(request);
    }
}
