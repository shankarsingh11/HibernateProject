package com.hibernate;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.internal.build.AllowSysOut;
import org.hibernate.query.Query;

import com.hibernate.entity.Product;
import com.hibernate.utility.Hibernateutil;

public class TestApp4 {

	public static void main(String[] args) {

		Session session = null;

		try {

			session = Hibernateutil.getSession();

			// Prepare Query object to hold HQL
			// partial loading
			Query<Object[]> query2 = session.createQuery("SELECT p.price,p.pname, p.qty FROM Product p WHERE p.pid IN (:pids)",
					Object[].class);

			// Set values to Named parameter
			query2.setParameterList("pids", List.of(1, 2,3)); // example product IDs

			// Execute query(Select price, qty from product where pid in
			// ("fossil","tissort"))
			List<Object[]> results = query2.getResultList();

			System.out.println("price\tpname\tqty");
			// process the list object
			results.forEach(row -> {

				for (Object object : row) {
					System.out.print(object + "\t");
				}
				System.out.println();
			});

		} catch (HibernateException he) {

			he.printStackTrace();

		} finally {

			Hibernateutil.closeSession(session);
			Hibernateutil.closeSessionFactory();
		}

	}

}
