package com.map;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class OneToOneDemo {
    public static void main(String[] args) {

        Configuration cfg=new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory factory= cfg.buildSessionFactory();

        Question q1=new Question();
        q1.setQ_id(101);
        q1.setQuestion("What is java");


        Answer ans1=new Answer();
        ans1.setAns_id(102);
        ans1.setAnswer("It is programming language");
        q1.setAnswer(ans1);

        Question q2=new Question();
        q2.setQ_id(201);
        q2.setQuestion("What is collection framework");


        Answer ans2=new Answer();
        ans2.setAns_id(202);
        ans2.setAnswer("It is work on only objects");
        q2.setAnswer(ans2);

        Session session=factory.openSession();
        Transaction tx=session.beginTransaction();
        session.save(q1);
        session.save(q2);
        tx.commit();
        session.close();
        factory.close();

    }
}
