package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.Scanner;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Insert Record");
        System.out.println("2. Delete Record");
        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();

        switch(choice)
        {
            case 1:
                System.out.print("Enter Name: ");
                String name = sc.next();

                System.out.print("Enter Description: ");
                String desc = sc.next();

                System.out.print("Enter Status: ");
                String status = sc.next();

                Library lib = new Library(name, desc, new Date(), status);

                session.save(lib);
                tx.commit();

                System.out.println("Record Inserted Successfully!");
                break;

            case 2:
                System.out.print("Enter ID to delete: ");
                int id = sc.nextInt();

                Library l = session.get(Library.class, id);

                if(l != null)
                {
                    session.delete(l);
                    tx.commit();
                    System.out.println("Record Deleted Successfully!");
                }
                else
                {
                    System.out.println("Record Not Found!");
                }
                break;

            default:
                System.out.println("Invalid Choice");
        }

        session.close();
        sf.close();
    }
}