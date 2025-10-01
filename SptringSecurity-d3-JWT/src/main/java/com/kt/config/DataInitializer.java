package com.kt.config;

import org.springframework.boot.CommandLineRunner;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.kt.entity.Product;
import com.kt.entity.Role;
import com.kt.repository.ProductRepository;
import com.kt.repository.RoleRepository;
import com.kt.dto.*;
import com.kt.service.UserService;

@Configuration
public class DataInitializer {

  @Bean
  CommandLineRunner init(RoleRepository roleRepo,
                         UserService userService,
                         ProductRepository productRepo) {
    return args -> {
      roleRepo.findByName("ROLE_ADMIN").orElseGet(() -> roleRepo.save(Role.builder().name("ROLE_ADMIN").build()));
      roleRepo.findByName("ROLE_USER").orElseGet(() -> roleRepo.save(Role.builder().name("ROLE_USER").build()));

      // Tạo admin mặc định nếu chưa có
      try {
        userService.register(new SignUpDto() {{
          setUsername("admin");
          setEmail("admin@example.com");
          setName("Administrator");
          setPassword("123");
          setEnabled(true);
        }}, true);
      } catch (Exception ignored) { }

      // Sản phẩm mẫu
      if (productRepo.count() == 0) {
        productRepo.save(Product.builder().name("Laptop ABC").price(15500.0).quantity(10).description("Laptop văn phòng").build());
        productRepo.save(Product.builder().name("Tai nghe XYZ").price(550.0).quantity(200).description("Bluetooth 5.1").build());
      }
    };
  }
}