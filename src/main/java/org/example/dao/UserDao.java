package org.example.dao;

import org.example.model.User;

import java.util.List;

public interface UserDao extends Dao<User>{
    User findById(int id);
    void delete(User user);
    void update(User user);

    void create(List<User> users);
}
