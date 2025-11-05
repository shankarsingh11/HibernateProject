package com.hibernate;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.Query;

import com.hibernate.entity.Product;
import com.hibernate.utility.Hibernateutil;

public class TestApp6 {

	public static void main(String[] args) {
		Session session = null;
		Integer id = 15;

		try {

			session = Hibernateutil.getSession();

			// Prepare Query object to hold HQL
			// partial loading

			Query<Product> query2 = session.createQuery("FROM Product p WHERE pid=:id", Product.class);

			// Set values to Named parameter
			query2.setParameter("id", id); // example product IDs

			// Execute query
			Product results = query2.uniqueResult();

			// process the list object
			if (results != null) {
				System.out.println(results);
			} else {
				System.out.println("Record not available for the given id :: " + id);
			}

		} catch (HibernateException he) {

			he.printStackTrace();

		} finally {

			Hibernateutil.closeSession(session);
			Hibernateutil.closeSessionFactory();
		}

	}

}
