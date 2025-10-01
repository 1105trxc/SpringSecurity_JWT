package com.kt.web;


import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.kt.model.Customer;

import java.util.List;

@RestController
public class CustomerController {

  // Dữ liệu mẫu gán cứng
  private final List<Customer> customers = List.of(
      Customer.builder().id("001").name("Nguyễn Hữu Trung").phoneNumber("0903817108").email("trunghuspkt@gmail.com").build(),
      Customer.builder().id("002").name("Hữu Trung").phoneNumber("0903000000").email("trunghuu@gmail.com").build()
  );

  // Không phân quyền
  @GetMapping({"/", "/hello"})
  public ResponseEntity<String> hello() {
    return ResponseEntity.ok("hello is Guest");
  }

  // Chỉ ADMIN
  @GetMapping("/customer/all")
  @PreAuthorize("hasAuthority('ROLE_ADMIN')")
  public ResponseEntity<List<Customer>> getCustomerList() {
    return ResponseEntity.ok(customers);
  }

  // Chỉ USER
  @GetMapping("/customer/{id}")
  @PreAuthorize("hasAuthority('ROLE_USER')")
  public ResponseEntity<Customer> getCustomerById(@PathVariable String id) {
    return customers.stream()
        .filter(c -> c.getId().equals(id))
        .findFirst()
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }
}