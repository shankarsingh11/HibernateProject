package com.hibernate.util;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.hibernate.entity.Student;

public class HibernateMySQLUtil {

	private static SessionFactory sessionFactory = null;
	private static Session session = null;

	static {

		try {
               sessionFactory = new Configuration().configure("mysql-hibernate.cfg.xml").addAnnotatedClass(Student.class).buildSessionFactory();

		} catch (HibernateException e) {
			throw new RuntimeException("SessionFactory creation is failed:: " + e.getMessage());
		}

	}

	// Getter for SessionFactory
	public static Session getSession() {
		if(session == null)
		session = sessionFactory.openSession();
		return session;
	}


	// Shutdown method
	public static void closeSession(Session session) {
		getSession().close();
	}

}
