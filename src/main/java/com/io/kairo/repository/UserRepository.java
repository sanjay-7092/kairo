package com.io.kairo.repository;

import com.io.kairo.entity.UserEntity;
import com.io.kairo.enums.UserStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {

    UserEntity findByUserNameAndStatus(String userName, UserStatus userStatus);

}
