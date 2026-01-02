package com.map;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Arrays;
import java.util.List;

public class OneToManyDemo {
    public static void main(String[] args) {
        System.out.println("One to Many and Many to One ");

        Configuration cfg=new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory factory= cfg.buildSessionFactory();

//        Department dept=new Department();
//        dept.setDept_id(2);
//        dept.setName("Supoort");
//
//
//        Emp emp=new Emp();
//        emp.setEmp_id(11);
//        emp.setName("Narsingh");
//        emp.setDepartment(dept);
//
//        Emp emp1=new Emp();
//        emp1.setEmp_id(12);
//        emp1.setName("Avinash");
//        emp1.setDepartment(dept);
//
//        Emp emp2=new Emp();
//        emp2.setEmp_id(13);
//        emp2.setName("Ganesh");
//        emp2.setDepartment(dept);
//
//        List<Emp> list= Arrays.asList(emp,emp1,emp2);
//
//        dept.setEmpList(list);
      Session session= factory.openSession();

        Transaction tx= session.beginTransaction();
//        session.save(dept);
//        session.save(emp);
//        session.save(emp1);
//        session.save(emp2);

        Department d=session.get(Department.class,1);
        System.out.println(d.getDept_id());
        System.out.println(d.getName());

        List<Emp> empList=d.getEmpList();
        System.out.println("Size :- "+empList.size());

        for(Emp e:empList){
            System.out.println("Employee name: "+e.getName()+" Employee ID : -"+e.getEmp_id());
        }


        tx.commit();

    }
}



