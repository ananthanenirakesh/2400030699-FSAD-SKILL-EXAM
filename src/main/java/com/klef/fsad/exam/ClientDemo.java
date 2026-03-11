package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration().configure().buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // Insert Record
        Product p = new Product("Laptop","Dell i5",new Date(),"Available");
        session.save(p);

        System.out.println("Record Inserted");

        // Update Record
        Product p2 = session.get(Product.class,1);

        if(p2 != null)
        {
            p2.setName("Updated Laptop");
            p2.setStatus("Sold");

            session.update(p2);

            System.out.println("Record Updated");
        }

        tx.commit();
        session.close();
        factory.close();
    }
}