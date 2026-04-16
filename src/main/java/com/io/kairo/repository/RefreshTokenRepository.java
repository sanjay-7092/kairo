package com.io.kairo.repository;

import com.io.kairo.entity.RefreshTokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshTokenEntity,Long> {

    /**
     *
     * @param token -> refresh token passed in method param
     * @return RefreshTokenEntity
     */
    Optional<RefreshTokenEntity> findByToken(String token);
}
