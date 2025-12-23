package com.example.springbootjpa.dao;

import com.example.springbootjpa.model.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserDao {

    @PersistenceContext
    private EntityManager em;

    public void addUser(User user) {
        em.persist(user);
    }

    public void updateUser(int id, String name, String email) {
        User user = em.find(User.class, id);
        user.setName(name);
        user.setEmail(email);
    }

    public void deleteUser(int id) {
        User user = em.find(User.class, id);
        em.remove(user);
    }

    public List<User> getAllUsers() {
        return em.createQuery("FROM User", User.class)
                .getResultList();
    }

}
