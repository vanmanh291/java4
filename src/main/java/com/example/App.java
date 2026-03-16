package com.example;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.swing.text.html.parser.Entity;

/**
 * Hello world!
 *
 */
public class App {
    public static void main( String[] args ){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("my-persistence-unit");
        EntityManager emtEntityManager = emf.createEntityManager();   
        System.out.println( "Hello World!" );
    }
}
