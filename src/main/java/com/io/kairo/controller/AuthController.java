package com.io.kairo.controller;

import com.io.kairo.datamodel.LoginRequest;
import com.io.kairo.datamodel.LoginResponse;
import com.io.kairo.datamodel.SignUpRequest;
import com.io.kairo.datamodel.SignUpResponse;
import com.io.kairo.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/sign-up")
    public ResponseEntity<SignUpResponse> signUp(@RequestBody SignUpRequest signUp){
           return ResponseEntity.ok(authService.signUp(signUp));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest){
        return ResponseEntity.ok(authService.login(loginRequest));
    }

}
