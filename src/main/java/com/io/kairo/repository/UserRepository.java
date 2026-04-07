package com.io.kairo.repository;

import com.io.kairo.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {

     /**
     * @param email -> fetch the user entity by email
     */
     Optional<UserEntity> findByEmail(String email);

     /**
      * @param googleId -> fetch the user by googleId
     */
     Optional<UserEntity> findByProviderId(String googleId);
}
