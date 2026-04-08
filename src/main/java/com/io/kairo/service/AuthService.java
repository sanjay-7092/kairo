package com.io.kairo.service;

import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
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
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {


    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JWTService jwtService;
    @Value("${google-client-id}")
    private String googleClientId;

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
        return generateLoginResponse(userEntity.get());
    }

    /**
     *
     * @param refreshToken -> return the accessToken by refreshToken
     * @return return access Token once that is expired
     */
    public LoginResponse refreshToken(String refreshToken){

        Claims claims = jwtService.validateAndExtractUser(refreshToken);

        String email = claims.getSubject();
        Optional<UserEntity> user = userRepository.findByEmail(email);
        if(user.isEmpty()){
            throw new RuntimeException("Invalid user token");
        }
       return generateLoginResponse(user.get());

    }

    /**
     *
     * @param idToken Signup the user via Google oauth google id token
     * @return -> returns the access token and refresh token
     * @throws Exception handle exception
     */
    public LoginResponse googleSignUp(String idToken) throws Exception {

        GoogleIdTokenVerifier verifier = new GoogleIdTokenVerifier.Builder(
                new NetHttpTransport(),
                GsonFactory.getDefaultInstance()
        )
                .setAudience(Collections.singletonList(googleClientId))
                .build();

        GoogleIdToken token = verifier.verify(idToken);

        if (token == null) {
            throw new RuntimeException("Invalid Google token");
        }

        GoogleIdToken.Payload payload = token.getPayload();

        String email = payload.getEmail();
        String name = (String) payload.get("name");
        String providerId = payload.getSubject();

        UserEntity user = userRepository.findByEmail(email)
                .orElseGet(() -> {
                    UserEntity newUser = new UserEntity();
                    newUser.setEmail(email);
                    newUser.setUserName(name);
                    newUser.setProviderId(providerId);
                    newUser.setAuthProvider(AuthProvider.GOOGLE);
                    return userRepository.save(newUser);
                });

        if (user.getProviderId() == null) {
            user.setProviderId(providerId);
            if (user.getAuthProvider() == AuthProvider.LOCAL) {
                user.setAuthProvider(AuthProvider.LOCAL_AND_GOOGLE);
            }
            userRepository.save(user);
        }
        return generateLoginResponse(user);
    }

    private LoginResponse generateLoginResponse(UserEntity user){
        String accessToken = jwtService.generateAccessToken(user);
        String newRefreshToken = jwtService.generateRefreshToken(user);

        return LoginResponse.builder()
                .refreshToken(newRefreshToken)
                .accessToken(accessToken)
                .userResponse(UserResponse.builder()
                        .provider(user.getAuthProvider())
                        .username(user.getUserName())
                        .email(user.getEmail())
                        .id(user.getId())
                        .build()
                )
                .build();
    }
}
