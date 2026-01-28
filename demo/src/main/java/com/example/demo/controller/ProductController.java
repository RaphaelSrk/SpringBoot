package com.example.demo.controller;


import com.example.demo.domain.Product;
import com.example.demo.domain.User;
import com.example.demo.repository.ProductRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @DeleteMapping
    public void deleteProduct(@RequestBody Product product){
        productRepository.deleteById(product.getId());
    }


    @GetMapping
    public List<Product> getProducts(@RequestParam(required = false) Integer categoryId) {

        return productRepository.findAll(categoryId);
    }

    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return productRepository.save(product);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Product> getSingleProduct(@PathVariable Integer id){
        Product product = productRepository.findById(id);
        if(product == null){
            return ResponseEntity.notFound().build();

        }
        return ResponseEntity.ok(product);
    }    @RequestMapping("/count")

    public long count(@RequestParam(required = false) Integer categoryId) {
        return productRepository.count(categoryId);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Integer id) {
        Product product = productRepository.findById(id);
        if (product == null) {
            return ResponseEntity.notFound().build();
        }

        productRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    }
