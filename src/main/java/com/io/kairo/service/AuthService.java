package com.io.kairo.service;

import com.io.kairo.datamodel.SignUpRequest;
import com.io.kairo.datamodel.SignUpResponse;
import com.io.kairo.datamodel.UserResponse;
import com.io.kairo.datamodel.LoginResponse;
import com.io.kairo.datamodel.LoginRequest;
import com.io.kairo.entity.UserEntity;
import com.io.kairo.enums.AuthProvider;
import com.io.kairo.repository.UserRepository;
import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {


    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JWTService jwtService;

    /**
     *
     * @param signUp -> get the username,password,email
     * @return SignUpResponse -> returns the access token and refresh token
     */
    public SignUpResponse signUp(SignUpRequest signUp){
        Optional<UserEntity> userEntity = userRepository.findByEmail(signUp.getEmail());
        if(userEntity.isPresent()){
            throw new RuntimeException("User already exist");
        }
        UserEntity user = new UserEntity();
        user.setEmail(signUp.getEmail());
        user.setUserName(signUp.getUsername());
        user.setPassword(passwordEncoder.encode(signUp.getPassword()));
        user.setAuthProvider(AuthProvider.LOCAL);
        UserEntity savedUser = userRepository.save(user);

        String accessToken = jwtService.generateAccessToken(savedUser);
        String refreshToken= jwtService.generateRefreshToken(savedUser);

        return SignUpResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .message("User Sign up successfully")
                .userResponse(UserResponse.builder()
                        .provider(savedUser.getAuthProvider())
                        .email(savedUser.getEmail())
                        .username(savedUser.getUserName())
                        .id(savedUser.getId())
                        .build())
                .build();

    }

    /**
     *
     * @param loginRequest -> get the email and password
     * @return -> returns the access token and refresh token
     */
    public LoginResponse login(LoginRequest loginRequest){
        Optional<UserEntity> userEntity = userRepository.findByEmail(loginRequest.getEmail());
        if(userEntity.isEmpty()){
            throw new RuntimeException("User not found");
        }
        if(!passwordEncoder.matches(loginRequest.getPassword(),userEntity.get().getPassword() )){
            throw new RuntimeException("Password doesn't matches");
        }
        String accessToken = jwtService.generateAccessToken(userEntity.get());
        String refreshToken = jwtService.generateRefreshToken(userEntity.get());

        return LoginResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .userResponse(UserResponse.builder()
                        .id(userEntity.get().getId())
                        .email(userEntity.get().getEmail())
                        .username(userEntity.get().getUserName())
                        .provider(userEntity.get().getAuthProvider())
                        .build())
                .build();

    }

    /**
     *
     * @param refreshToken -> return the accessToken by refreshToken
     * @return return accessTokken once that is expired
     */
    public LoginResponse refreshToken(String refreshToken){

        Claims claims = jwtService.validateAndExtractUser(refreshToken);

        String email = claims.getSubject();
        Optional<UserEntity> user = userRepository.findByEmail(email);
        if(user.isEmpty()){
            throw new RuntimeException("Invalid user token");
        }
        String accessToken = jwtService.generateAccessToken(user.get());
        String newRefreshToken = jwtService.generateRefreshToken(user.get());

        return LoginResponse.builder()
                .refreshToken(newRefreshToken)
                .accessToken(accessToken)
                .userResponse(UserResponse.builder()
                        .provider(user.get().getAuthProvider())
                        .username(user.get().getUserName())
                        .email(user.get().getEmail())
                        .id(user.get().getId())
                        .build()
                )
                .build();

    }
}
