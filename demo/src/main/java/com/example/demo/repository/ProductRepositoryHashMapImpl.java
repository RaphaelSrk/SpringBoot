package com.example.demo.repository;
import com.example.demo.domain.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class ProductRepositoryHashMapImpl implements ProductRepository{

    private final Map<Integer, Product> products = new HashMap<Integer,Product>();
    private int counter = 1;

    @Override
    public List<Product> findAll(Integer CategoryId) {
        return new ArrayList<Product>(products.values());
    }
    @Override
    public Product findById(int id){
        return products.get(id);
    }

    @Override
    public Product save(Product product) {
        if(product.getId() == null){
        product.setId(counter++);}

        products.put(product.getId(), product);
        return product;
    }

    @Override
    public void deleteById(int id){
        products.remove(id);
    }

    @Override
    public long count(Integer categoryId){
        return products.size();
    }
}
