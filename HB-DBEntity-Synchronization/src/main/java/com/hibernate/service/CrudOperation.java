package com.hibernate.service;

import java.io.IOException;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.hibernate.entity.Employee;
import com.hibernate.utility.HibernateUtil;

public class CrudOperation {

	public static SessionFactory sessionFactory = null;
	public static Session session = null;
	// public static Transaction transaction = null;

	public static void updateData() throws IOException {
		int id = 1;

		try {

			sessionFactory = HibernateUtil.getSessionFactory();
			session = sessionFactory.openSession();

			Employee employee = session.get(Employee.class, id);
			System.out.println("Before updation in the table::" + employee);

			if (employee != null) {

				System.in.read();// go to db make the changes
				session.refresh(employee);
				System.out.println("After updation in the table::" + employee);

			} else {

				System.out.println("record available for the given id :: " + id);

			}

		} catch (HibernateException he) {

			he.printStackTrace();

		}
		catch(Exception e) {
			
			e.printStackTrace();
		}finally {
			HibernateUtil.closeSession();
		}
	}

}
