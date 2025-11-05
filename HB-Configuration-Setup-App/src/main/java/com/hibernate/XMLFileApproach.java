package com.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.hibernate.entity.Employee;

public class XMLFileApproach {

	public static void main(String[] args) {

		SessionFactory sessionFactory = null;
		Session session = null;
		int id = 1;

		try {
			
			// Setting the properties for configuration object using pure java code 	
			Configuration configuration = new Configuration();
	        configuration.configure("hibernate.cfg.xml");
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
