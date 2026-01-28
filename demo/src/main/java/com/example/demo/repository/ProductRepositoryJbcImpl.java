package com.example.demo.repository;

import com.example.demo.domain.Product;
import org.springframework.context.annotation.Primary;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public class ProductRepositoryJbcImpl implements ProductRepository {
    private final JdbcTemplate jdbc;

    public ProductRepositoryJbcImpl(JdbcTemplate jdbc){
        this.jdbc = jdbc;
    }
    @Override
    public Product save(Product product){
        if(product.getId() == null){
            String sql = "insert into `product` (name, price, category_id) Values(?,?,?)";
            jdbc.update(sql,product.getName(), product.getPrice(), product.getCategoryId());

            Integer id = jdbc.queryForObject("select LAST_INSERT_ID()", Integer.class);
            product.setId(id);
        }else{
            String sql = "update `product` set name = ?, price = ?, category_id = ? where id = ? ";
            jdbc.update(sql,product.getName(), product.getPrice(),product.getCategoryId(), product.getId());
        }
        return product;
    }

    @Override
    public Product findById(int id){
        String sql = "SELECT id, name, price , category_id FROM `product` WHERE id = ?";
        try {
            return jdbc.queryForObject(sql, new ProductRowMapper(), id);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }
    @Override
    public List<Product> findAll(Integer categoryId){
        if(categoryId == null){
        String sql = "select id, name, price, category_id from `product`";
        return jdbc.query(sql, new ProductRowMapper());}
        else{
            String sql = "select id, name, price, category_id from `product` where category_id = ?";
            return jdbc.query(sql, new ProductRowMapper(), categoryId);
        }
    }

    @Override
    public void deleteById(int id){
        String sql = "delete from `product` where id = ?";

        jdbc.update(sql,id);

    }

    @Override
    public long count(Integer categoryId){
        if(categoryId == null){
        String sql = "select count(name) from `product`";

        return jdbc.queryForObject(sql, Long.class);}
        else{
            String sql = "Select count(name) from `product` where category_id = ?";

            return jdbc.queryForObject(sql, Long.class,categoryId);
        }

    }


}
