package com.example.raji;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;



/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	Scanner src=new Scanner(System.in);
        StandardServiceRegistry ssr=new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
        Metadata md=new MetadataSources(ssr).getMetadataBuilder().build();
        SessionFactory sf=md.buildSessionFactory();
        Session s=sf.openSession();
        Transaction t=s.beginTransaction();
        login l=new login();
        System.out.println("enter email");
        l.setEmail(src.next());
        System.out.println("enter name");
        l.setName(src.next());
        System.out.println("enter password");
        l.setPassword(src.next());
        s.persist(l);
        t.commit();
        sf.close();
        s.close();
        System.out.println("succesfully inserted");
        }
}
