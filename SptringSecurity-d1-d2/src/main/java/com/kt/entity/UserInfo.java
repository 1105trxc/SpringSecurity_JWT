package com.kt.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserInfo {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  @Column(nullable = false, unique = true, length = 100)
  private String name;     // username

  @Column(length = 150)
  private String email;

  @Column(nullable = false, length = 100)
  private String password; // đã mã hoá BCrypt

  @Column(nullable = false, length = 200)
  private String roles;    // ví dụ: "ROLE_ADMIN" hoặc "ROLE_USER" hoặc "ROLE_ADMIN,ROLE_USER"
}