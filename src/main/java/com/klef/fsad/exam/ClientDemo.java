package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;

public class ClientDemo {
    public static void main(String[] args) {
  
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory sessionFactory = cfg.buildSessionFactory();

        Long generatedId;

        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();

            Hospital hospital = new Hospital("City Hospital", "A general hospital", LocalDate.now(), "Active", "123 Main St", "555-1234");
            generatedId = (Long) session.save(hospital);

            session.getTransaction().commit();
            System.out.println("Inserted Hospital with ID: " + generatedId);
        }

       
        try (Session session = sessionFactory.openSession()) {
            Hospital found = session.get(Hospital.class, generatedId);
            System.out.println("Retrieved: " + found);
        }

        sessionFactory.close();
    }
}