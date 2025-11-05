package com.hibernate;

import java.io.IOException;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hibernate.entity.BankAccount;
import com.hibernate.utility.Hibernateutil;

public class SelectRecordApp {

	public static void main(String[] args) throws IOException {

		Session session = null;
		Transaction transaction = null;
		boolean flag = false;
		BankAccount account = null;
		
		Integer id = 1;

		try {

			session = Hibernateutil.getSession();

			if (session != null) {

				 account = session.get(BankAccount.class, id);

				if (account != null) {
					System.out.println("Before chanages..");
					System.out.println(account);
					transaction = session.beginTransaction();

				    account.setHolderName("Shankar Singh");
					
					session.merge(account);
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
				System.out.println(account);
				
			} else {
				transaction.rollback();
				System.out.println("Record updation failed");
			}

			Hibernateutil.closeSession(session);
			Hibernateutil.closeSessionFactory();
		}

	}

}
