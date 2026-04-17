package com.io.kairo.service;

import com.io.kairo.entity.RefreshTokenEntity;
import com.io.kairo.repository.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;

    public RefreshTokenEntity save(RefreshTokenEntity refreshToken){
        return refreshTokenRepository.save(refreshToken);
    }

    public RefreshTokenEntity validateAndRevoke(String refreshToken){
        Optional<RefreshTokenEntity> token = refreshTokenRepository.findByToken(refreshToken);
        if(token.isEmpty()){
            throw new RuntimeException("Token was invalid");
        }
        if(token.get().getExpiryDate().isAfter(LocalDateTime.now())){
            throw new RuntimeException("Token was expired");
        }
        if(token.get().getRevoked()){
            throw new RuntimeException("Token was revoked");
        }
        token.get().setRevoked(true);
        return refreshTokenRepository.save(token.get());
    }
    public RefreshTokenEntity getByToken(String refreshToken){
        return refreshTokenRepository.findByToken(refreshToken).orElseThrow(()->
                new RuntimeException("Token was not found"));
    }

    public void revokeByUserId(Long userId){
        List<RefreshTokenEntity> tokens = refreshTokenRepository.findByUserEntityIdAndRevokedFalse(userId);
        List<RefreshTokenEntity> revokedTokens = tokens.stream()
                .peek(token -> token.setRevoked(true))
                .toList();

        refreshTokenRepository.saveAll(revokedTokens);
    }
}
