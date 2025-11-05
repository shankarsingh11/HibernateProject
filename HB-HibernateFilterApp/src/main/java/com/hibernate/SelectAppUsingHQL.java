package com.hibernate;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Filter;
import org.hibernate.query.Query;

import com.hibernate.entity.BankAccount;
import com.hibernate.utility.Hibernateutil;

public class SelectAppUsingHQL {

	public static void main(String[] args) {
		Session session = null;

		try {

			session = Hibernateutil.getSession();

			Filter filter = session.enableFilter("FILTER_BANK_ACCOUNT_STATUS");
			filter.setParameter("accType1", "blocked");
			filter.setParameter("accType2", "closed");

			Query<BankAccount> query1 = session.createQuery("FROM BankAccount WHERE balance >=:amt", BankAccount.class);
			query1.setParameter("amt", 10000);
			List<BankAccount> details = query1.list();
			  System.out.println("=== Filtered Accounts (excluding blocked/closed) ===");
			details.forEach(System.out::println);
			
			 session.disableFilter("FILTER_BANK_ACCOUNT_STATUS");

			Query<BankAccount> query2 = session.createQuery("FROM BankAccount WHERE balance >=:amt",
					BankAccount.class);
			query2.setParameter("amt", 10000);
			List<BankAccount> account1 = query2.list();
			
			 System.out.println("\n=== All Accounts (filter disabled) ===");
			account1.forEach(System.out::println);

		} catch (HibernateException he) {

			he.printStackTrace();

		} finally {

			Hibernateutil.closeSession(session);
			Hibernateutil.closeSessionFactory();
		}

	}

}
