package com.kt.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.kt.dto.SignUpDto;
import com.kt.entity.Role;
import com.kt.entity.Users;
import com.kt.repository.RoleRepository;
import com.kt.repository.UserRepository;

import java.util.HashSet;
import java.util.Set;

@Service
public class UserService {

  private final UserRepository userRepository;
  private final RoleRepository roleRepository;
  private final PasswordEncoder passwordEncoder;

  public UserService(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
    this.userRepository = userRepository;
    this.roleRepository = roleRepository;
    this.passwordEncoder = passwordEncoder;
  }

  public Users register(SignUpDto dto, boolean asAdmin) {
    if (userRepository.existsByUsername(dto.getUsername())) {
      throw new IllegalArgumentException("Username đã tồn tại");
    }
    if (userRepository.existsByEmail(dto.getEmail())) {
      throw new IllegalArgumentException("Email đã tồn tại");
    }
    Users u = Users.builder()
        .username(dto.getUsername())
        .email(dto.getEmail())
        .name(dto.getName())
        .enabled(dto.isEnabled())
        .password(passwordEncoder.encode(dto.getPassword()))
        .build();

    Set<Role> roles = new HashSet<>();
    String roleName = asAdmin ? "ROLE_ADMIN" : "ROLE_USER";
    Role role = roleRepository.findByName(roleName)
        .orElseGet(() -> roleRepository.save(Role.builder().name(roleName).build()));
    roles.add(role);
    u.setRoles(roles);
    return userRepository.save(u);
  }
}