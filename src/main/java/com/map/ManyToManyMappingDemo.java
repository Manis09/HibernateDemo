package com.map;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.List;

public class ManyToManyMappingDemo {
     public static void main(String[] args) {
/*       Studentss student1=new Studentss();
       student1.setStuId(11);
       student1.setStuName("manish");
       student1.setCity("Bhopal");

       Studentss student2=new Studentss();
       student2.setStuId(12);
       student2.setStuName("manish");
       student2.setCity("Bhopal");

       Studentss student3=new Studentss();
       student3.setStuId(13);
       student3.setStuName("manish");
       student3.setCity("Bhopal");

       Course course1=new Course();
       course1.setCourseId(101);
       course1.setCourseName("JAVA");
       course1.setDuration(6);

       Course course2=new Course();
       course2.setCourseId(102);
       course2.setCourseName("PYTHON");
       course2.setDuration(6);

       Course course3=new Course();
       course3.setCourseId(103);
       course3.setCourseName("HTML");
       course3.setDuration(1);

       Course course4=new Course();
       course4.setCourseId(104);
       course4.setCourseName("CSS");
       course4.setDuration(1);

       List<Studentss> list1=new ArrayList<>();
       List<Course> list2=new ArrayList<>();

       list1.add(student1);
       list1.add(student2);
       list1.add(student3);

       list2.add(course1);
       list2.add(course2);
       list2.add(course3);
       list2.add(course4);

       student1.setCourses(list2);
       student2.setCourses(list2);*/


         Configuration cfg=new Configuration();
         cfg.configure("hibernate.cfg.xml");
         SessionFactory factory= cfg.buildSessionFactory();
         Session session=factory.openSession();
         Transaction tx= session.beginTransaction();

         /*session.save(student1);
         session.save(student2);
         session.save(student3);
         session.save(course1);
         session.save(course2);
         session.save(course3);
         session.save(course4);*/

         Course c=session.get(Course.class,101);
         System.out.println("Course ID : "+c.getCourseId()+", Course name: "+c.getCourseName()+", Course duration: "+c.getDuration());
         List<Studentss> studentssList=c.getList();
         for(Studentss s:studentssList){
             System.out.println("Student id: "+s.getStuId()+", Student name: "+s.getStuName()+", Student city: "+s.getCity());
         }


         tx.commit();
         session.close();


     }
}
