package com.hibernate;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;
import com.hibernate.entity.Product;
import com.hibernate.utility.Hibernateutil;

public class DeleteApp {

	public static void main(String[] args) {

		Session session = null;
		Transaction transaction = null;
		int count = 0;
		boolean flag = false;

		try {

			session = Hibernateutil.getSession();

			transaction = session.beginTransaction();

			// Prepare Query object to hold HQL
			// HQL DELETE query single Id
			
			/*
			 * MutationQuery query2 = session.createMutationQuery(
			 * "DELETE FROM Product WHERE pid = :Id" );
			 */
			  
			// HQL DELETE query with IN clause
	            MutationQuery query2 = session.createMutationQuery(
	                "DELETE FROM Product WHERE pid IN :pids"
	            );

			
			// Set Parameter Values

			query2.setParameter("pids", 2);
			query2.setParameter("pids", 1);

			// Execute query
			count = query2.executeUpdate();

			flag = true;

		} catch (HibernateException he) {
			he.printStackTrace();
			flag = false;

		} finally {

			if (flag) {
				transaction.commit();
				System.out.println("no of row affected :: " + count);
			} else {
				transaction.rollback();
				System.out.println("no of row affected :: " + count);

			}

			Hibernateutil.closeSession(session);
			Hibernateutil.closeSessionFactory();
		}

	}

}
