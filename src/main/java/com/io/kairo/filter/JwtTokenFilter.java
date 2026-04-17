package com.io.kairo.filter;

import com.io.kairo.datamodel.User;
import com.io.kairo.service.JWTService;
import com.io.kairo.service.UserService;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.nio.file.AccessDeniedException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtTokenFilter extends OncePerRequestFilter {

    private final JWTService jwtService;
    private final UserService userService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws IOException, ServletException {

        String headerToken = request.getHeader("Authorization-token");


        if (headerToken != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            try {
                Claims claims = jwtService.validateAndExtractUser(headerToken);
                String email = claims.getSubject();
                User user = userService.getUserByEmail(email);
                UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(
                        user, null,
                        user.getUserRole() != null ? List.of(new SimpleGrantedAuthority("ROLE_".concat(user.getUserRole().toString()))) : null
                );
                SecurityContextHolder.getContext().setAuthentication(token);
            } catch (Exception e) {
                throw new AccessDeniedException("401 : Error while Athuentication");
            }
        }
        filterChain.doFilter(request, response);

    }
}
