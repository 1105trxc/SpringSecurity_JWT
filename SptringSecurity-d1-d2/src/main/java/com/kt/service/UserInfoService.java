package com.kt.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.kt.repository.UserInfoRepository;
import com.kt.security6.UserInfoUserDetails;

@Service
public class UserInfoService implements UserDetailsService {

  private final UserInfoRepository repository;

  public UserInfoService(UserInfoRepository repository) {
    this.repository = repository;
  }

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    return repository.findByName(username)
        .map(UserInfoUserDetails::new)
        .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
  }
}