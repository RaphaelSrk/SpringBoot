package com.example.demo.repository;

import com.example.demo.domain.Product;

import java.util.List;

public interface ProductRepository {

    Product save(Product product);

    Product findById(int id);

    List<Product> findAll(Integer categoryId);

    void deleteById(int id);

    long count(Integer categoryId);


}
