package com.example.demo.repository;
import com.example.demo.domain.User;
import org.springframework.context.annotation.Primary;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepositoryJdbcImpl implements UserRepository {

    private final JdbcTemplate jdbc;

    public UserRepositoryJdbcImpl(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public User save(User user) {
        if (user.getId() == null) {
            // INSERT
            String sql = "INSERT INTO `user` (name, email) VALUES (?, ?)";
            jdbc.update(sql, user.getName(), user.getEmail());

            // MySQL erzeugt die ID automatisch – darum lesen wir sie danach zurück
            Integer id = jdbc.queryForObject("SELECT LAST_INSERT_ID()", Integer.class);
            user.setId(id);
        } else {
            // UPDATE
            String sql = "UPDATE `user` SET name = ?, email = ? WHERE id = ?";
            jdbc.update(sql, user.getName(), user.getEmail(), user.getId());
        }
        return user;
    }


    @Override
    public User findById(int id) {
        String sql = "SELECT id, name, email FROM `user` WHERE id = ?";

        try {
            return jdbc.queryForObject(sql, new UserRowMapper(), id);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public List<User> findAll() {
        String sql = "SELECT id, name, email FROM `user`";
        return jdbc.query(sql, new UserRowMapper());
    }



    @Override
    public void deleteById(int id) {

        String sql = "DELETE FROM `user` WHERE id = ?";

        jdbc.update(sql,id);
    }
}