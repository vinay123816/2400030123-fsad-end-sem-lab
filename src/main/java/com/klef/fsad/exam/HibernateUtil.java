package com.klef.fsad.exam;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * HibernateUtil - Utility class for managing SessionFactory
 * Implements singleton pattern to ensure only one SessionFactory instance
 */
public class HibernateUtil {

    private static SessionFactory sessionFactory;

    /**
     * Private constructor to prevent instantiation
     */
    private HibernateUtil() {
    }

    /**
     * Get or create SessionFactory
     * @return SessionFactory instance
     */
    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                // Create the SessionFactory using the configuration from hibernate.cfg.xml
                sessionFactory = new Configuration()
                        .configure("hibernate.cfg.xml")
                        .addAnnotatedClass(Transport.class)
                        .buildSessionFactory();
            } catch (Exception e) {
                System.err.println("SessionFactory creation failed!");
                e.printStackTrace();
                throw new ExceptionInInitializerError(e);
            }
        }
        return sessionFactory;
    }

    /**
     * Close the SessionFactory
     */
    public static void closeSessionFactory() {
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
        }
    }
}
