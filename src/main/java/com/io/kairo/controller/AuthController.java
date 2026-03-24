package com.io.kairo.controller;

import com.io.kairo.service.GoogleAuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/google")
@RequiredArgsConstructor
public class AuthController {

    private final GoogleAuthService authService;

}
