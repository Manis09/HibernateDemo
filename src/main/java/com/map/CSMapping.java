package com.map;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class CSMapping {
    public static void main(String[] args) {

        Customer customer=new Customer();
        customer.setId(101);
        customer.setName("Manish");
        customer.setCity("Bhopal");


        Order order1=new Order();
        order1.setId(1);
        order1.setName("Laptop");
        order1.setCustomer(customer);

        Order order2=new Order();
        order2.setId(2);
        order2.setName("Mobile");

        customer.addOrder(order1);
        customer.addOrder(order2);

        SessionFactory factory=new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = factory.openSession();
       Transaction t= session.beginTransaction();

       session.save(customer);
       t.commit();

       session.close();
       factory.close();


    }
}
