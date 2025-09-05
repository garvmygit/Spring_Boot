package com.example.shop.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.shop.repository.ProductRepository;
import com.example.shop.model.Product;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired ProductRepository productRepo;

    @GetMapping
    public List<Product> all(){ return productRepo.findAll(); }

    @GetMapping("/{id}")
    public Product one(@PathVariable Long id){ return productRepo.findById(id).orElseThrow(); }

    @PostMapping
    public Product create(@RequestBody Product p){ return productRepo.save(p); }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product p){
      p.setId(id);
      return productRepo.save(p);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){ productRepo.deleteById(id); }
}
