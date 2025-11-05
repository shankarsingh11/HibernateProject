package com.hibernate;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.Query;

import com.hibernate.entity.BankAccount;
import com.hibernate.utility.Hibernateutil;

public class SelectQueryApp {

	@SuppressWarnings("null")
	public static void main(String[] args) {
		Session session = null;
		
		Query<BankAccount> query = session.createQuery("FROM BankAccount", BankAccount.class);
		
		List<BankAccount> account = query.getResultList();
		
         
		account.forEach(System.out::println);
		try {

			session = Hibernateutil.getSession();
			
			

		} catch (HibernateException he) {

			he.printStackTrace();

		} finally {

			Hibernateutil.closeSession(session);
			Hibernateutil.closeSessionFactory();
		}

	}

}
