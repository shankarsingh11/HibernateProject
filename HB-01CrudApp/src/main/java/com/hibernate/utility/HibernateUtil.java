package com.hibernate.utility;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

	private static SessionFactory sessionFactory;
   
	Session session ;
	static {

		try {

			// Load Configuration and Build Sessionfactory
			Configuration configuration = new Configuration();
			// loads from src/main/resources
			configuration.configure("hibernate.cfg.xml");
			sessionFactory = configuration.buildSessionFactory();

		} catch (HibernateException e) {
			throw new RuntimeException("SessionFactory creation is failed:: " + e.getMessage());
		}

	}

	// Getter for SessionFactory
	public static SessionFactory getSessionFactory() {
		return sessionFactory;
	}
	
	 // Helper method to get a new session
    public static Session getSession() {
        return getSessionFactory().openSession();
    }

    // Shutdown method
    public static void closeSession() {
        getSessionFactory().close();
    }
	
	

}
