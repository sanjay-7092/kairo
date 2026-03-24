package com.io.kairo.config;

import com.io.kairo.filter.JwtTokenFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtTokenFilter jwtTokenFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
       return http
               .csrf(csrf -> csrf.disable())
               .sessionManagement(s ->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
               .authorizeHttpRequests(auth ->
                               auth.requestMatchers("auth/google").permitAll()
                                       .requestMatchers("auth/google").permitAll()
                                       .anyRequest().authenticated()
                       ).addFilterBefore(jwtTokenFilter, UsernamePasswordAuthenticationFilter.class)
               .build();

    }

    @Bean
    public PasswordEncoder passwordEnocder(){
        return new BCryptPasswordEncoder();
    }
}
