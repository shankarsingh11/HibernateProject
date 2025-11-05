package com.hibernate;

import java.io.IOException;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hibernate.entity.Student;
import com.hibernate.util.HibernateMySQLUtil;

public class InsertApp2{


	public static void main(String[] args) throws IOException {

		Session session = null;
		Transaction transaction = null;
		boolean flag = false;

		try {

			session = HibernateMySQLUtil.getSession();
			transaction = session.beginTransaction();

			if (transaction != null) {

				Student student = new Student();

				student.setSaddress("dehli");
				student.setSage(30);
				student.setSname("shankar");
				session.persist(student);
				flag = true;
			}

		} catch (HibernateException e) {
			e.printStackTrace();

		} catch (Exception e) {
			e.printStackTrace();

		} finally {

			if (flag) {
				System.in.read();
				transaction.commit();
				System.out.println("data inserted seccussfully..");
			} else {
				System.out.println("data insetion failed...");
			}

		}

	}

}
