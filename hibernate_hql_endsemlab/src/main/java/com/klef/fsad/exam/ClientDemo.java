package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Invoice.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        try {
            session.beginTransaction();

            // Insert
            session.save(new Invoice("Test1", new Date(), "PAID"));
            session.save(new Invoice("Test2", new Date(), "PENDING"));

            session.getTransaction().commit();

            // Fetch all using HQL (no WHERE)
            session.beginTransaction();

            Query<Invoice> query = session.createQuery("from Invoice", Invoice.class);
            List<Invoice> list = query.getResultList();

            for (Invoice i : list) {
                System.out.println(i.getId() + " " + i.getName() + " " + i.getStatus());
            }

            session.getTransaction().commit();

        } finally {
            session.close();
            factory.close();
        }
    }
}
