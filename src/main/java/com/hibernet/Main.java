
package com.hibernet;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {

    public static void main(String[] args) {

        // Hibernate Configuration
        SessionFactory factory = new Configuration()
                .addAnnotatedClass(Alien.class)
                .configure()
                .buildSessionFactory();

        createAlien(factory);

        readAlien(factory);

        updateAlien(factory);

        readAlien(factory);

        deleteAlien(factory);

        factory.close();
    }


    // CREATE - Insert New Record
    public static void createAlien(SessionFactory factory) {

        Session session = factory.openSession();

        Transaction transaction = session.beginTransaction();

        Alien a1 = new Alien();

        a1.setAid(104);
        a1.setAname("Karthik");
        a1.setTech("Spring Boot");

        session.persist(a1);

        transaction.commit();

        session.close();

        System.out.println("Alien Created Successfully");
    }


    // READ - Retrieve Existing Record
    public static void readAlien(SessionFactory factory) {

        Session session = factory.openSession();

        Alien a1 = session.find(Alien.class, 104);

        if (a1 != null) {
            System.out.println("Alien Details: " + a1);
        } else {
            System.out.println("Alien Not Found");
        }

        session.close();
    }


    // UPDATE - Modify Existing Record
    public static void updateAlien(SessionFactory factory) {

        Session session = factory.openSession();

        Transaction transaction = session.beginTransaction();

        Alien a1 = session.find(Alien.class, 104);

        if (a1 != null) {

            a1.setAname("Nisha");
            a1.setTech("Spring Boot");

            System.out.println("Alien Updated Successfully");

        } else {
            System.out.println("Alien Not Found");
        }

        transaction.commit();

        session.close();
    }


    // DELETE - Remove Existing Record
    public static void deleteAlien(SessionFactory factory) {

        Session session = factory.openSession();

        Transaction transaction = session.beginTransaction();

        Alien a1 = session.find(Alien.class, 104);

        if (a1 != null) {

            session.remove(a1);

            System.out.println("Alien Deleted Successfully");

        } else {
            System.out.println("Alien Not Found");
        }

        transaction.commit();

        session.close();
    }
}

