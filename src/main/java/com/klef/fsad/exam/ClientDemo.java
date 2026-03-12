package com.klef.fsad.exam;
import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure();
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();
        Invoice i1 = new Invoice("Laptop Purchase", new Date(), "Paid", 50000);
        Invoice i2 = new Invoice("Mobile Purchase", new Date(), "Pending", 20000);

        session.save(i1);
        session.save(i2);

        tx.commit();

        System.out.println("Records Inserted Successfully");

        Session session2 = sf.openSession();
        String hql = "from Invoice";
        Query query = session2.createQuery(hql);
        List<Invoice> list = query.list();

        System.out.println("\nInvoice Records:");

        for(Invoice inv : list)
        {
            System.out.println(inv.getId()+" "+inv.getName()+" "+inv.getDate()+" "+inv.getStatus()+" "+inv.getAmount());
        }

        session2.close();
        sf.close();
    }
}