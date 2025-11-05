package com.hibernate;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.Query;

import com.hibernate.entity.Product;
import com.hibernate.utility.Hibernateutil;

public class TestApp2 {

	public static void main(String[] args) {

		Session session = null;

		try {

			session = Hibernateutil.getSession();

			// Prepare Query object to hold HQL

			Query<Product> query2 = session.createQuery("FROM Product WHERE pid IN(:prod1,:prod2)", Product.class); // Select
																													// *from
																													// product
			// Set values to Named parameter

			query2.setParameter("prod1", "fossil");
			query2.setParameter("prod2", "tissort");

			// Execute query(Select *from product where pname in ("fossil","tissort"))

			List<Product> product = query2.list();

			// process the list object
			product.forEach(System.out::println);

		} catch (HibernateException he) {

			he.printStackTrace();

		} finally {

			Hibernateutil.closeSession(session);
			Hibernateutil.closeSessionFactory();
		}

	}

}
