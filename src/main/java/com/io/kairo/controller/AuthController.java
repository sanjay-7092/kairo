package com.io.kairo.controller;

import com.io.kairo.datamodel.*;
import com.io.kairo.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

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

    @GetMapping("/refresh-token")
    public ResponseEntity<LoginResponse> refreshToken(
            @RequestParam(name = "refreshToken") String refreshToken){
        return ResponseEntity.ok(authService.refreshToken(refreshToken));

    }
    @PostMapping("/google")
    public ResponseEntity<LoginResponse> googleSignUp(@RequestBody GoogleLoginRequest googleLoginRequest) throws Exception{
        return ResponseEntity.ok(authService.googleSignUp(googleLoginRequest));
    }

    @PostMapping("/logout")
    public void logout(@RequestParam String refreshToken){
        authService.logout(refreshToken);
    }

    @PostMapping("/logout-all")
    public ResponseEntity<String> logoutAllDevices(@RequestParam String refreshToken){
        return  ResponseEntity.ok(authService.logoutAllDevice(refreshToken));
    }
}
