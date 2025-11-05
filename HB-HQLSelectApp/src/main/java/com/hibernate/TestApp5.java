package com.hibernate;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.Query;
import com.hibernate.utility.Hibernateutil;

public class TestApp5 {

	public static void main(String[] args) {
		Session session = null;

		try {

			session = Hibernateutil.getSession();

			// Prepare Query object to hold HQL
			// partial loading

			Query<Integer> query2 = session.createQuery("SELECT p.price FROM Product p WHERE p.pid IN (:pids)",
					Integer.class);

			// Set values to Named parameter
			query2.setParameterList("pids", List.of(1, 2, 3)); // example product IDs

			// Execute query
			List<Integer> results = query2.getResultList();

			System.out.println("price");
			// process the list object
			results.forEach(System.out::println);

		} catch (HibernateException he) {

			he.printStackTrace();

		} finally {

			Hibernateutil.closeSession(session);
			Hibernateutil.closeSessionFactory();
		}

	}

}
