package com.kt.entity;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Entity
@Table(name = "roles")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Role implements Serializable {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "role_id")
  private Long id;

  @Column(name = "role_name", length = 50, nullable = false, unique = true, columnDefinition = "nvarchar(50)")
  private String name; // ví dụ: ROLE_ADMIN, ROLE_USER
}