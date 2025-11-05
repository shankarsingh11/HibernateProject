package com.hibernate;

import java.io.IOException;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hibernate.entity.MobileCustomer;
import com.hibernate.utility.Hibernateutil;

public class SelectRecordApp {

	public static void main(String[] args) throws IOException {

		Session session = null;
		Transaction transaction = null;
		boolean flag = false;
		MobileCustomer customer = null;
		Integer id = 1;

		try {

			session = Hibernateutil.getSession();

			if (session != null) {

				 customer = session.get(MobileCustomer.class, id);

				if (customer != null) {
					System.out.println("Before chanages..");
					System.out.println(customer);
					transaction = session.beginTransaction();

					customer.setCname("Manik");
					customer.setCallerTune("rcbrcbrcbrcbrcb..");
					session.merge(customer);
					flag = true;

				} else
					System.out.println("Record not available for the given id : " + id);

			}

		} catch (HibernateException he) {
			he.printStackTrace();

		} finally {

			if (flag) {
				transaction.commit();
				System.out.println("Record updated successfully..");
				System.out.println("Record after modification..");
				System.out.println(customer);
				
			} else {
				transaction.rollback();
				System.out.println("Record updation failed");
			}

			Hibernateutil.closeSession(session);
			Hibernateutil.closeSessionFactory();
		}

	}

}
