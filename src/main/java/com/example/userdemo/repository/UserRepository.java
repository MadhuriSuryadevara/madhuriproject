package com.example.userdemo.repository;

import com.example.userdemo.entity.UserEntity;
import org.apache.catalina.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity,Long> {

    boolean existsByEmailIgnoreCase(String email);
    boolean existsByUsername(String username);

    Optional<UserEntity> findByEmailIgnoreCase(String email);
    Optional<UserEntity> findByVerificationToken(String token);


}
