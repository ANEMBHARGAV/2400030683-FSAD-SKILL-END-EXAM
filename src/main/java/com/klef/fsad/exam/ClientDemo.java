package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // INSERT
        Shipment s1 = new Shipment("Order1", "2026-05-01", "Delivered");
        Shipment s2 = new Shipment("Order2", "2026-05-02", "Pending");

        session.save(s1);
        session.save(s2);

        System.out.println("Inserted Successfully");

        // DELETE using HQL
        int deleteId = 1;

        Query query = session.createQuery("delete from Shipment where id = :sid");
        query.setParameter("sid", deleteId);

        int result = query.executeUpdate();
        System.out.println("Deleted Rows: " + result);

        tx.commit();

        session.close();
        factory.close();
    }
}