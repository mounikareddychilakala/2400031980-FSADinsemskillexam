package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        // Load Hibernate Configuration
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        // Create SessionFactory
        SessionFactory sf = cfg.buildSessionFactory();

        // Open Session
        Session session = sf.openSession();

        // Begin Transaction
        Transaction tx = session.beginTransaction();

        // Insert Record
        Ticket t = new Ticket(1,"Movie Ticket","2026-03-12","Booked");
        session.save(t);

        System.out.println("Ticket Inserted Successfully");

        tx.commit();
        session.close();

        // UPDATE USING HQL
        Session session2 = sf.openSession();
        Transaction tx2 = session2.beginTransaction();

        String hql = "update Ticket set name=?1 , status=?2 where id=?3";

        Query query = session2.createQuery(hql);

        query.setParameter(1,"Concert Ticket");
        query.setParameter(2,"Confirmed");
        query.setParameter(3,1);

        int result = query.executeUpdate();

        System.out.println("Rows Updated = " + result);

        tx2.commit();

        session2.close();
        sf.close();
    }
}