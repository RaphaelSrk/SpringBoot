package com.example.demo.repository;


import com.example.demo.domain.Product;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Repository
@Primary
public class ProductRepositoryJpaImpl implements ProductRepository {


    @PersistenceContext
    private EntityManager em;

    @Override
    public Product save(Product product){
        if(product.getId() == null){
            em.persist(product);
            return product;
        }
        else{
            return em.merge(product);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Product findById(int id){
        return em.find(Product.class, id);
    }


    @Override
    @Transactional(readOnly = true)
    public List<Product> findAll(Integer categoryId){
        if(categoryId == null){
            return em.createQuery(
                    "Select p from Product p", Product.class
            ).getResultList();
        }else{
            return em.createQuery(
                        "SELECT p FROM Product p WHERE p.categoryId = :catId", Product.class
                )
                .setParameter("catId", categoryId)
                .getResultList();}

    }
    @Override
    public void deleteById(int id){
        Product product = em.find(Product.class, id);
        if (product != null){
            em.remove(product);
        }
    }

    @Override
    public long count(Integer categoryId){

        if(categoryId == null) {
            return em.createQuery(
                    "select count(p) from Product p", Long.class
            ).getSingleResult();
        }
        else{
            return em.createQuery(
                    "select count(p) from Product p where p.categoryId = :catId", Long.class
            )
                    .setParameter("catId", categoryId)
                    .getSingleResult();
        }
    }
}
