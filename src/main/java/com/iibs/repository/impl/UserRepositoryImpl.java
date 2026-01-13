package com.iibs.repository.impl;


import java.util.Date;
import java.util.List;

import com.iibs.entity.User;
import com.iibs.repository.UserRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

public class UserRepositoryImpl  implements UserRepository {
    private EntityManager em;
    public UserRepositoryImpl(EntityManager em) {
        this.em = em;
       // this.initialize();
    }

    @Override
    public User save(User entity) {
         em.getTransaction().begin();
         em.persist(entity);
         em.getTransaction().commit();
         return entity;
    }

    @Override
    public User findById(Long id) {
        return em.find(User.class, id);
    }

    @Override
    public void update(User entity) {
          em.refresh(entity);
        em.getTransaction().begin();
      
        em.merge(entity);
        em.getTransaction().commit();
    }

    @Override
    public void delete(User entity) {
          em.refresh(entity);
          em.getTransaction().begin();
          em.remove(entity);
         em.getTransaction().commit();
    }

    
    private void initialize() {
          em.getTransaction().begin();
       for (int i = 0; i < 10; i++) {
         User user=new User();
           user.setName("User"+i);
           user.setCreateAt(new Date());
          em.persist(user);
       }
         em.getTransaction().commit();
    }

    @Override
    public List<User> findAll() {
        String jpql="SELECT u FROM User u";
        TypedQuery<User> query=em.createQuery(jpql,User.class);
        return query.getResultList();
    }

    
    
}
