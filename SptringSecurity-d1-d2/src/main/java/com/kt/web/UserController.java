package com.kt.web;

import org.springframework.web.bind.annotation.*;

import com.kt.entity.UserInfo;
import com.kt.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

  private final UserService userService;

  public UserController(UserService userService) {
    this.userService = userService;
  }

  @PostMapping("/new")
  public String addUser(@RequestBody UserInfo userInfo) {
    return userService.addUser(userInfo);
  }
}