package com.hibernate;

import java.io.IOException;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hibernate.entity.MobileCustomer;
import com.hibernate.utility.Hibernateutil;

public class InsertRecordApp {

	public static void main(String[] args) throws IOException {

		Session session = null;
		Transaction transaction = null;
		boolean flag = false;

		try {

			session = Hibernateutil.getSession();

			if (session != null)
				transaction = session.beginTransaction();

			if (transaction != null) {

				MobileCustomer customer = new MobileCustomer();

				customer.setCname("Deepak");
				customer.setMobileno(919560582611L);
				customer.setCallerTune("RCB RCB ...");

				session.persist(customer);
				System.in.read();
				System.out.println(customer);

				flag = true;

			}

		} catch (HibernateException he) {
			he.printStackTrace();

		} finally {

			if (flag) {
				transaction.commit();
				System.out.println("Data insert successfully...");
			} else {
				transaction.rollback();
				System.out.println("Data insertion falied...");
			}

		}

		Hibernateutil.closeSession(session);
		Hibernateutil.closeSessionFactory();

	}

}
