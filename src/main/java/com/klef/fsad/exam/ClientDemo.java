package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Date;

@SpringBootApplication
public class ClientDemo {

    public static void main(String[] args) {

        SpringApplication.run(ClientDemo.class, args);

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")   // IMPORTANT
                .addAnnotatedClass(Service.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // INSERT
        Service s = new Service();
        s.setId(1);
        s.setName("Cleaning");
        s.setDate(new Date());
        s.setStatus("Pending");
        s.setDescription("Room cleaning");

        session.persist(s);

        // HQL UPDATE
        String hql = "update Service set name=:name, status=:status where id=:id";

        Query query = session.createQuery(hql);
        query.setParameter("name", "Updated Service");
        query.setParameter("status", "Completed");
        query.setParameter("id", 1);

        int result = query.executeUpdate();
        System.out.println("Rows Updated: " + result);

        tx.commit();
        session.close();
        factory.close();
    }
}