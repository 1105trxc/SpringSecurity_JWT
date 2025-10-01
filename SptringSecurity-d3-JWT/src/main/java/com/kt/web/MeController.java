package com.kt.web;

import java.security.Principal;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class MeController {

  @GetMapping("/me")
  public ResponseEntity<?> me(Authentication authentication, Principal principal) {
    if (authentication == null) return ResponseEntity.status(401).build();
    Set<String> roles = authentication.getAuthorities().stream()
        .map(GrantedAuthority::getAuthority)
        .collect(Collectors.toSet());
    return ResponseEntity.ok(new MeDto(principal.getName(), roles));
  }

  record MeDto(String username, Set<String> roles) {}
}
