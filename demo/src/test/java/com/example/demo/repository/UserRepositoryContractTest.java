package com.example.demo.repository;

import com.example.demo.domain.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@Transactional
@SpringBootTest
class UserRepositoryContractTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void save_assignsId() {
        User user = new User(null, "Test User", uniqueEmail());
        User saved = userRepository.save(user);

        assertNotNull(saved.getId());
    }

    @Test
    void findById_returnsSavedUser() {
        User saved = userRepository.save(new User(null, "Mia", uniqueEmail()));

        User found = userRepository.findById(saved.getId());

        assertNotNull(found);
        assertEquals(saved.getId(), found.getId());
        assertEquals("Mia", found.getName());
        assertEquals(saved.getEmail(), found.getEmail());
    }

    @Test
    void findById_notFound_andReturnsNull() {
        Integer notValidId = -1;

        User found = userRepository.findById(notValidId);

        assertNull(found);
    }

    @Test
    void findAll_containsSavedUser() {
        User saved = userRepository.save(new User(null, "Noah", uniqueEmail()));

        List<User> all = userRepository.findAll();

        assertFalse(all.isEmpty());
        assertTrue(all.stream().anyMatch(u -> u.getId().equals(saved.getId())));
    }

    @Test
    void deleteById_deletesExistingUser() {
        User saved = userRepository.save(new User(null, "Lina", uniqueEmail()));

        userRepository.deleteById(saved.getId());

        User afterDelete = userRepository.findById(saved.getId());
        assertNull(afterDelete);
    }

    @Test
    void deleteById_notExisting_doesNotThrow() {
        Integer notValidId = -1;
        assertDoesNotThrow(() -> userRepository.deleteById(notValidId));
    }


    private String uniqueEmail() {
        return "test+" + UUID.randomUUID() + "@example.com";
    }
}
