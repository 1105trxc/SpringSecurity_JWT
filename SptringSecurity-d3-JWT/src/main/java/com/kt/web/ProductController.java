package com.kt.web;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.kt.entity.Product;
import com.kt.service.ProductServices;

@Controller
public class ProductController {

  private final ProductServices productServices;

  public ProductController(ProductServices productServices) {
    this.productServices = productServices;
  }

  @GetMapping("/")
  public String index(Model model) {
    model.addAttribute("products", productServices.listAll());
    return "index";
  }

  @GetMapping("/new")
  public String newProduct(Model model) {
    model.addAttribute("product", new Product());
    model.addAttribute("action", "/save");
    return "new_product";
  }

  @PostMapping("/save")
  public String save(@Valid @ModelAttribute("product") Product product, BindingResult result, Model model) {
    if (result.hasErrors()) {
      model.addAttribute("action", "/save");
      return "new_product";
    }
    productServices.save(product);
    return "redirect:/";
  }

  @GetMapping("/edit/{id}")
  public String edit(@PathVariable Long id, Model model) {
    Product p = productServices.get(id);
    if (p == null) return "redirect:/";
    model.addAttribute("product", p);
    model.addAttribute("action", "/update/" + id);
    return "edit_product";
  }

  @PostMapping("/update/{id}")
  public String update(@PathVariable Long id, @Valid @ModelAttribute("product") Product product, BindingResult result, Model model) {
    if (result.hasErrors()) {
      model.addAttribute("action", "/update/" + id);
      return "edit_product";
    }
    product.setId(id);
    productServices.save(product);
    return "redirect:/";
  }

  @GetMapping("/delete/{id}")
  public String delete(@PathVariable Long id) {
    productServices.delete(id);
    return "redirect:/";
  }
}