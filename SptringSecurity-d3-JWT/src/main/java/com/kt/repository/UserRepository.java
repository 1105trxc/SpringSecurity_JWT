package com.kt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kt.entity.Users;

import java.util.Optional;

public interface UserRepository extends JpaRepository<Users, Long> {
  Optional<Users> findByUsernameOrEmail(String username, String email);
  Optional<Users> findByUsername(String username);
  boolean existsByUsername(String username);
  boolean existsByEmail(String email);
}