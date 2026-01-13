package com.iibs;

import com.iibs.core.PUFactory;
import com.iibs.repository.UserRepository;
import com.iibs.repository.impl.UserRepositoryImpl;

import jakarta.persistence.EntityManager;


public class Main {
    public static void main(String[] args) {
        
        EntityManager em=PUFactory.create();
        //UserRepository userRepository=new UserRepositoryImpl(em);
       // System.out.println( userRepository.findById(1L));
      /*   userRepository.findAll().stream().forEach(u->{
            System.out.println(u);
        });
        */

    }
}