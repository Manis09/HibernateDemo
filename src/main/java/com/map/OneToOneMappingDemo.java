package com.map;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class OneToOneMappingDemo {
    public static void main(String[] args) {
        System.out.println("One to one mapping");
        Configuration cfg=new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory factory= cfg.buildSessionFactory();

        Employee e1=new Employee();
        e1.setEmp_id(123);
        e1.setName("Manish");

        IDCard id1=new IDCard();
        id1.setCard_Id(456);
        id1.setCard_Number("456876");


        id1.setEmployee(e1);
        e1.setIdCard(id1);

        Session session=factory.openSession();
        Transaction tx=session.beginTransaction();

        session.save(id1);
        tx.commit();
        session.close();
        factory.close();
        System.out.println("Done");




    }
}
