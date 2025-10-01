package com.kt.service.impl;

import org.springframework.stereotype.Service;

import com.kt.service.ProductServices;

import java.util.List;

import com.kt.entity.Product;
import com.kt.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductServices {

  private final ProductRepository repo;

  public ProductServiceImpl(ProductRepository repo) {
    this.repo = repo;
  }

  @Override
  public List<Product> listAll() { return repo.findAll(); }

  @Override
  public Product save(Product product) { return repo.save(product); }

  @Override
  public Product get(Long id) { return repo.findById(id).orElse(null); }

  @Override
  public void delete(Long id) { repo.deleteById(id); }
}