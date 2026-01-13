package com.iibs.core;



import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class PUFactory {
      private static EntityManagerFactory emf=null;
    private PUFactory() {
    }
   public  static  EntityManager create(){
    if (emf==null){
        emf=Persistence.createEntityManagerFactory("JPAIIBS");
    }
    return emf.createEntityManager();
  }
}
