package com.tutorial;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.mapping.Property;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Date;
import java.util.Properties;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) throws IOException {
        System.out.println("Project started");

        /*Student student = new Student();
        student.setId(102);
        student.setName("Dani");
        student.setCity("Nanded");
        System.out.println(student);

        *//*Address address=new Address();
        address.setCity("Bhopal");
        address.setStreet("Street No 1");
        address.setOpen(true);
        address.setAddedDate(new Date());
        address.setX(2525);

        FileInputStream fir=new FileInputStream("src/main/java/manish.jpg");
        byte[] data=new byte[fir.available()];
        fir.read(data);
        address.setImage(data);*//*
*/
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();

        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();

        transaction.commit();
        session.close();
        System.out.println(session.isConnected());


    }
}
