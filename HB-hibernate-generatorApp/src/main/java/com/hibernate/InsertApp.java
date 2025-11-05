package com.hibernate;

import java.io.IOException;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.hibernate.entity.Student;
import com.hibernate.util.HibernateUtil;

public class InsertApp {

	public static void main(String[] args) throws IOException {

		SessionFactory sessionFactory = null;
		Session session = null;
		Transaction transaction = null;
		boolean flag = false;
		int id = 1;

		try {

			sessionFactory = HibernateUtil.getSessionFactory();
			session = sessionFactory.openSession();
			transaction = session.beginTransaction();

			// Student employee = session.get(Student.class, id);

			if (transaction != null) {
				
				Student student = new Student();
				// use setter in assigned only not for increament 
				//student.setSid(4);
				
				student.setSaddress("dehli");
				student.setSage(35);
				student.setSname("ramcharit");
				session.persist(student);
				flag = true;
			}

		} catch (HibernateException e) {
			e.printStackTrace();

		}catch (Exception e) {
			e.printStackTrace();

		} finally {
			
			if(flag) {
				System.in.read();
				transaction.commit();
				System.out.println("data inserted seccussfully..");
			}else {
				System.out.println("data insetion failed...");
			}
			
			
			
		}

	}

}
