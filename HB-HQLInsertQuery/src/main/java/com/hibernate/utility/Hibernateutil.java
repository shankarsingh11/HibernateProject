package com.hibernate.utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.hibernate.entity.InsurancePolicy;
import com.hibernate.entity.PremiumInsurancePolicy;


public class Hibernateutil {

	private static SessionFactory sessionFactory = null;
	private static Session session = null;

	static {

		try {

			Configuration configuration = new Configuration();

			String file = "src/main/java/com/hibernate/properties/hibernate.properties";
			FileInputStream fis = new FileInputStream(file);
			Properties properties = new Properties();
			properties.load(fis);
			
			configuration.setProperties(properties);

			configuration.addAnnotatedClass(InsurancePolicy.class).addAnnotatedClass(PremiumInsurancePolicy.class);

			sessionFactory = configuration.buildSessionFactory();

		} catch (HibernateException | FileNotFoundException he) {
			he.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	public static Session getSession() {
		session = sessionFactory.openSession();
		return session;
	}

	public static void closeSession(Session session) {
		
		if(session!= null)
		session.close();
	}
	
	public static void closeSessionFactory()
	{
		if(sessionFactory != null)
		{
			sessionFactory.close();
		}
	}

}
