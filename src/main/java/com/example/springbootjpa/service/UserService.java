package com.example.springbootjpa.service;

import com.example.springbootjpa.dao.UserDao;
import com.example.springbootjpa.model.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserService {

    private final UserDao userDao;

    public UserService(UserDao userDao) {
        this.userDao = userDao;
    }

    public void addUser(User user) {
        userDao.addUser(user);
    }

    public List<User> getAllUsers() {
        return userDao.getAllUsers();
    }

    public void updateUser(int id, String name, String email) {
        userDao.updateUser(id, name, email);
    }

    public void deleteUser(int id) {
        userDao.deleteUser(id);
    }
}
