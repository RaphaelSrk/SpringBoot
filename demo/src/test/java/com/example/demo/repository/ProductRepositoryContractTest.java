package com.example.demo.repository;

import com.example.demo.domain.Product;
import com.example.demo.domain.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Transactional
@SpringBootTest
public class ProductRepositoryContractTest {
    @Autowired
    private ProductRepository productRepository;

    @Test
    void save_assignsId() {
        Product product = new Product(12, "Test Product", 12,2);
        Product saved = productRepository.save(product);

        assertNotNull(saved.getId());
    }
    @Test
    void findById_returnsSavedUser() {
        Product saved = productRepository.save(new Product(null, "Pfanne", 21,2));

        Product found = productRepository.findById(saved.getId());

        assertNotNull(found);
        assertEquals(saved.getId(), found.getId());
        assertEquals("Pfanne", found.getName());
        assertEquals(saved.getPrice(), found.getPrice());
    }
    @Test
    void findById_notFound_andReturnsNull() {
        Integer notValidId = -1;

        Product found = productRepository.findById(notValidId);

        assertNull(found);
    }
    @Test
    void findAll_containsSavedUser() {
        Product saved = productRepository.save(new Product(null, "Noah", 126,2));

        List<Product> all = productRepository.findAll(null);

        assertFalse(all.isEmpty());
        assertTrue(all.stream().anyMatch(u -> u.getId().equals(saved.getId())));
    }

    @Test
    void deleteById_deletesExistingUser() {
        Product saved = productRepository.save(new Product(null, "Lina", 12,2));

        productRepository.deleteById(saved.getId());

        Product afterDelete = productRepository.findById(saved.getId());
        assertNull(afterDelete);
    }
    @Test
    void deleteById_notExisting_doesNotThrow() {
        Integer notValidId = -1;
        assertDoesNotThrow(() -> productRepository.deleteById(notValidId));
    }
    @Test
    void count_products(){
        Product saved = productRepository.save(new Product(null, "Kuchen", 12,2));

        Product found = productRepository.findById(saved.getId());
        assertNotNull(found);
        assertEquals(saved.getId(), found.getId());
        assertEquals("Kuchen", found.getName());
        assertEquals(saved.getPrice(), found.getPrice());
        assertEquals(productRepository.count(null), 109);
    }

    @Test
    void count_products_per_category(){
        assertEquals(productRepository.count(8), 14);
    }

    @Test
    void findByCategoryId(){
        Product saved = productRepository.save(new Product(null, "Noah", 126,2));

        List<Product> all = productRepository.findAll(2);

        assertFalse(all.isEmpty());
        assertTrue(all.stream().anyMatch(u -> u.getId().equals(saved.getId())));
    }
}
