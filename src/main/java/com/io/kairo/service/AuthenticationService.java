package com.io.kairo.service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.io.kairo.constants.UserAttributes;
import com.io.kairo.datamodel.User;
import com.io.kairo.datamodel.UserRequest;
import com.io.kairo.datamodel.UserResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;

@Service
public class AuthenticationService {

    private final UserService userService;

    @Value("${auth.jwt.secret}")
    private String authSecretKey;

    public AuthenticationService(UserService userService) {
        this.userService = userService;
    }

    /**
     * Validates user login based on provided userName and password
     * 1. Fetches user based on provided userName
     * 2. Validates userRequest password and valid user's password
     *
     * @param userRequest -> request to login
     * @return userDetails -> returns UserResponse if credentials matches
     */
    public UserResponse validateUserRequest(UserRequest userRequest) {
        User user = userService.getUserByUserRequest(userRequest.getUserName(), userRequest.getPassword());
        String userToken = generateUserToken(user);
        return UserResponse.builder()
                .isLoggedIn(true)
                .token(userToken)
                .generatedAt(ZonedDateTime.now())
                .build();
    }

    /**
     * Generates token for verified user
     *
     * @param user -> Verified user passed to created token
     * @return JWT Token for verified user
     */
    private String generateUserToken(User user) {

        return JWT.create()
                .withClaim(UserAttributes.USER_ID, user.getId())
                .withClaim(UserAttributes.USER_NAME, user.getUserName())
                .withClaim(UserAttributes.EMAIL, user.getEmail())
                .withClaim(UserAttributes.USER_ROLE, user.getUserRole().toString())
                .withClaim(UserAttributes.USER_STATUS, user.getStatus().toString())
                .withExpiresAt(Instant.now().plus(1, ChronoUnit.DAYS))
                .sign(Algorithm.HMAC256(authSecretKey));

    }

}
