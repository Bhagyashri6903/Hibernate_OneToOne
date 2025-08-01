package com.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Person;
import com.entity.Passport;

public class InsertData {
    public static void main(String[] args) {

       
        Configuration cfg = new Configuration().configure();
        cfg.addAnnotatedClass(Person.class);
        cfg.addAnnotatedClass(Passport.class);

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        
        Passport passport = new Passport();
        passport.setPassportNumber("A12345678");

       
        Person person = new Person();
        person.setName("Bhagyashri Patil");
        person.setPassport(passport);

        
        session.save(person);

        
        tx.commit();

       
        session.close();
        factory.close();

        System.out.println("Person and Passport inserted successfully.");
    }
}
