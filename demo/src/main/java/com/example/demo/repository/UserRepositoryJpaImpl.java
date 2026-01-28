package com.example.demo.repository;

import com.example.demo.domain.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Primary
@Repository
@Transactional
public class UserRepositoryJpaImpl implements UserRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    public User save(User user) {
        if (user.getId() == null) {
            // Neues Entity → persist
            em.persist(user);
            // Nach persist() hat user eine generierte ID
            return user;
        } else {
            // Bestehendes Entity → merge
            return em.merge(user);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public User findById(int id) {
        return em.find(User.class, id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> findAll() {
        return em.createQuery(
                "SELECT u FROM User u", User.class
        ).getResultList();
    }

    @Override
    public void deleteById(int id) {
        // TODO: Implementieren
        // Tip: em.remove()
        User user = em.find(User.class,id);
        if(user!= null){
            em.remove(user);
        }

    }
}













