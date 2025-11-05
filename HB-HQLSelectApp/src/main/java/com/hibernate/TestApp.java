package com.hibernate;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.Query;

import com.hibernate.entity.Product;
import com.hibernate.utility.Hibernateutil;

public class TestApp {

	public static void main(String[] args) {

		Session session = null;

		try {

			session = Hibernateutil.getSession();

			// Prepare Query object to hold HQL
		//	Query<Product> query2 = session.createQuery("FROM Product", Product.class); // Select *from product
			Query<Product> query2 = session.createQuery("FROM Product WHERE pid>=2", Product.class); // Select *from product

			// Execute query
			List<Product> product = query2.list();

			product.forEach(System.out::println);
			

		} catch (HibernateException he) {

			he.printStackTrace();

		} finally {

			Hibernateutil.closeSession(session);
			Hibernateutil.closeSessionFactory();
		}

	}

}
