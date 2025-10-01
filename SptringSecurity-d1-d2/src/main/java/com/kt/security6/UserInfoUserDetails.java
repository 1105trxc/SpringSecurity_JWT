package com.kt.security6;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.kt.entity.UserInfo;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class UserInfoUserDetails implements UserDetails {

  private final String username;
  private final String password;
  private final List<GrantedAuthority> authorities;

  public UserInfoUserDetails(UserInfo u) {
    this.username = u.getName();
    this.password = u.getPassword();
    this.authorities = Stream.of(u.getRoles().split(","))
        .map(String::trim)
        .filter(s -> !s.isEmpty())
        .map(SimpleGrantedAuthority::new) // yêu cầu chuỗi phải có tiền tố ROLE_
        .collect(Collectors.toList());
  }

  @Override public Collection<? extends GrantedAuthority> getAuthorities() { return authorities; }
  @Override public String getPassword() { return password; }
  @Override public String getUsername() { return username; }
  @Override public boolean isAccountNonExpired() { return true; }
  @Override public boolean isAccountNonLocked() { return true; }
  @Override public boolean isCredentialsNonExpired() { return true; }
  @Override public boolean isEnabled() { return true; }
}
