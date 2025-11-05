package com.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.hibernate.entity.Employee;

public class PureJavaApproach {

	public static void main(String[] args) {

		SessionFactory sessionFactory = null;
		Session session = null;
		int id = 1;

		try {

			// Setting the properties for configuration object using pure java code
			Configuration configuration = new Configuration();

			// Database Connection Settings
			configuration.setProperty("hibernate.connection.driver_class", "com.mysql.cj.jdbc.Driver");
			configuration.setProperty("hibernate.connection.url", "jdbc:mysql://localhost:3306/ineuron");
			configuration.setProperty("hibernate.connection.username", "shankar");
			configuration.setProperty("hibernate.connection.password", "Sh9560@@##");

			// HibernateSettings
			configuration.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
			configuration.setProperty("hibernate.show_sql", "true");
			configuration.setProperty("hibernate.format_sql", "true");
			configuration.setProperty("hibernate.hbm2ddl.auto", "update");
			
			// provide information about mapping file
			configuration.addAnnotatedClass(Employee.class);

			sessionFactory = configuration.buildSessionFactory();
			session = sessionFactory.openSession();

			Employee employee = session.get(Employee.class, id);

			if (employee != null) {

				System.out.println("Before updation in the table::" + employee);
			} else {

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
