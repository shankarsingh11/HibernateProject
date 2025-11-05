package com.hibernate;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Filter;
import org.hibernate.query.NativeQuery;

import com.hibernate.entity.BankAccount;
import com.hibernate.utility.Hibernateutil;

public class SelectAppUsingNativeSQL {

	@SuppressWarnings({ "unchecked", "deprecation" })
	public static void main(String[] args) {
		Session session = null;

		try {

			session = Hibernateutil.getSession();

			Filter filter = session.enableFilter("FILTER_BANK_ACCOUNT_STATUS");
			filter.setParameter("accType1", "blocked");
			filter.setParameter("accType2", "closed");

			NativeQuery<BankAccount> nquery1 = session.createNativeQuery("select *from bankaccount where balance >=:amt");
			nquery1.setParameter("amt", 10000);
			nquery1.addEntity(BankAccount.class);
			List<BankAccount> details = nquery1.list();
			  System.out.println("=== Filtered Accounts (excluding blocked/closed) ===");
			details.forEach(System.out::println);
			
			 session.disableFilter("FILTER_BANK_ACCOUNT_STATUS");

			NativeQuery<BankAccount> nquery2 = session.createNativeQuery("select *from bankaccount where balance >=:amt");
			nquery2.setParameter("amt", 10000);
			nquery2.addEntity(BankAccount.class);
			
			List<BankAccount> account1 = nquery2.list();
			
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
