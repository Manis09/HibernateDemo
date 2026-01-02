package com.map;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class OtoMapping {
    public static void main(String[] args) {

        SessionFactory factory=new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

        Students student1=new Students();
        student1.setStdId(1);
        student1.setName("Manish");
        student1.setCity("Bhopal");

        Students student2=new Students();
        student2.setStdId(2);
        student2.setName("Mani");
        student2.setCity("Bhopal");

        Students student3=new Students();
        student3.setStdId(3);
        student3.setName("Gourav");
        student3.setCity("Bhopal");

        Certifate certifate=new Certifate();
        certifate.setCertificateId(101);
        certifate.setCertName("Hibernate");
        certifate.setDuration(2);

        student1.setCertifate(certifate);
        student2.setCertifate(certifate);
        student3.setCertifate(certifate);

        Session session=factory.openSession();
        Transaction t= session.beginTransaction();
        session.save(student1);
        session.save(student2);
        session.save(student3);
        t.commit();

        session.close();
    }
}
