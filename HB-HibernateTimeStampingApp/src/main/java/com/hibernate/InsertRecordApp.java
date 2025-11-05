package com.hibernate;

import java.io.IOException;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hibernate.entity.BankAccount;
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

				BankAccount account = new BankAccount();

				account.setHolderName("shakar");
				account.setBalance(5000);

				session.persist(account);
				System.in.read();
				System.out.println(account);

				flag = true;

			}

		} catch (HibernateException he) {
			he.printStackTrace();

		} finally {

			if (flag) {
				transaction.commit();
				System.out.println("Data inserted successfully...");
			} else {
				transaction.rollback();
				System.out.println("Data insertion falied...");
			}
			
			Hibernateutil.closeSession(session);
			Hibernateutil.closeSessionFactory();

		}

		

	}

}
