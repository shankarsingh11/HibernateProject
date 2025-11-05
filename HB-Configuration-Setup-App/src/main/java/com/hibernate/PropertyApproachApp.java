package com.hibernate;

import java.io.FileInputStream;
import java.util.Properties;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.hibernate.entity.Employee;

public class PropertyApproachApp {

	public static void main(String[] args) {

		SessionFactory sessionFactory = null;
		Session session = null;
		int id = 2;

		
		try {
			
			// Setting the properties for configuration object using pure java code 	
			Configuration configuration = new Configuration();// by default Hibernate searches for hibernate.properties file
            
			// hibernate properties file location
			String file = "hibernate.properties";
			FileInputStream fis = new FileInputStream(file);
			Properties properties = new Properties();
			properties.load(fis);
			
			configuration.setProperties(properties);
			
			// provide information about mapping file
			configuration.addAnnotatedClass(Employee.class);

			sessionFactory = configuration.buildSessionFactory();
			session = sessionFactory.openSession();
			
			Employee employee = session.get(Employee.class,id);
			
			if(employee!= null) {
				
				System.out.println("Before updation in the table::" + employee);
			}else {
				
				System.out.println("record not available for the given id ::" + id);
			}
			

		} catch (Exception e) {
			e.printStackTrace();
		
		}finally {
			
			session.close();
			sessionFactory.close();
		}

	}

}
