package com.example.hibernate;
import java.io.Serializable;
import com.example.module.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
public class Prgm {
public static void main(String[] args){
    Configuration config= new Configuration();
    config.configure();
    config.addAnnotatedClass(Student.class);

    SessionFactory sessionFactory=config.buildSessionFactory();
    Session session=sessionFactory.openSession();
    Transaction transaction=session.beginTransaction();


    //Logics
    Student s1 = new Student(6,"koushik kolla","KOUSHIKKOLLA51@GMAIL.COM");
    Serializable id = (Serializable) session.save(s1);
    System.out.println(id);
    transaction.commit();
}

}
