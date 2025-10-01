package com.kt.web;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import com.kt.dto.AuthResponse;
import com.kt.dto.LoginDto;
import com.kt.dto.SignUpDto;
import com.kt.entity.Users;
import com.kt.security.JwtTokenProvider;
import com.kt.service.UserService; // fixed wrong package import

@RestController
@RequestMapping("/api/auth")
public class AuthController {

  private final UserService userService;
  private final AuthenticationManager authenticationManager;
  private final JwtTokenProvider jwtTokenProvider;

  public AuthController(UserService userService,
                        AuthenticationManager authenticationManager,
                        JwtTokenProvider jwtTokenProvider) {
    this.userService = userService;
    this.authenticationManager = authenticationManager;
    this.jwtTokenProvider = jwtTokenProvider;
  }

  // Đăng ký user thường
  @PostMapping("/signup")
  public ResponseEntity<Users> signup(@RequestBody SignUpDto dto) {
    return ResponseEntity.ok(userService.register(dto, false));
  }

  // Tạo admin (tuỳ chọn, nên tắt ở production)
  @PostMapping("/signup-admin")
  public ResponseEntity<Users> signupAdmin(@RequestBody SignUpDto dto) {
    return ResponseEntity.ok(userService.register(dto, true));
  }

  // Đăng nhập lấy JWT
  @PostMapping("/login")
  public ResponseEntity<AuthResponse> login(@RequestBody LoginDto dto) {
    Authentication auth = authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(dto.getUsernameOrEmail(), dto.getPassword())
    );
    UserDetails principal = (UserDetails) auth.getPrincipal();
    String token = jwtTokenProvider.generateToken(principal);
    Set<String> roles = principal.getAuthorities().stream().map(GrantedAuthority::getAuthority).collect(Collectors.toSet());
    return ResponseEntity.ok(new AuthResponse(token, "Bearer", principal.getUsername(), roles));
  }
}