package com.hibernate;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import com.hibernate.entity.BankAccount;
import com.hibernate.utility.Hibernateutil;

public class DeleteRecord{

	@SuppressWarnings("removal")
	public static void main(String[] args) {

		Session session = null;
		Transaction transaction = null;
		boolean flag = false;

		try {

			session = Hibernateutil.getSession();
			transaction = session.beginTransaction();

			// Load the persistent entity first
			BankAccount account = session.get(BankAccount.class, 12345);

			if (account != null) {
				session.remove(account); // Now Hibernate can safely delete
				flag = true;
			} else {
				System.out.println("No record found for accno = 12345");
			}

		} catch (HibernateException he) {
			he.printStackTrace();
			flag = false;
		} finally {

			if (flag) {
				transaction.commit();
				System.out.println("Record deleted successfully");
			} else {
				transaction.rollback();
				System.out.println("Record deletion failed. Transaction rolled back.");
			}
			Hibernateutil.closeSession(session);
			Hibernateutil.closeSessionFactory();
		}

	}

}