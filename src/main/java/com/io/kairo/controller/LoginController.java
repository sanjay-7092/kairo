package com.io.kairo.controller;


import com.io.kairo.datamodel.UserRequest;
import com.io.kairo.datamodel.UserResponse;
import com.io.kairo.service.AuthenticationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {

    private final AuthenticationService authenticationService;

    public LoginController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponse> userLoginRequest(
            @RequestBody UserRequest userRequest
            ){
        UserResponse userResponse = authenticationService.validateUserRequest(userRequest);
        return new ResponseEntity<>(userResponse, HttpStatus.OK);
    }

}
