package com.hibernate;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.MutationQuery;
import com.hibernate.utility.Hibernateutil;

public class UpdateApp {

	public static void main(String[] args) {

		Session session = null;
		Transaction transaction = null;
		int count = 0;
		boolean flag = false;

		try {

			session = Hibernateutil.getSession();

			transaction = session.beginTransaction();

			// Prepare Query object to hold HQL
			/*
			 * Query<Product> query2 = session
			 * .createQuery("UPDATE Product SET qty = qty+:newqty WHERE pname LIKE:initialLetter"
			 * );
			 */
			
	MutationQuery query2 = 	session.createMutationQuery("UPDATE Product SET qty =:newqty,pname =:newname,price =:newprice WHERE pid =:ids");
			
			// Set Parameter Values

			query2.setParameter("newqty",10);
			query2.setParameter("newname","newFastruck");
			query2.setParameter("newprice", 10000);
			query2.setParameter("ids", 3);
			query2.setParameter("ids", 1);
			query2.setParameter("ids", 2);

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
