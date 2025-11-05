package com.hibernate;

import org.hibernate.HibernateException;
import org.hibernate.Session;

import com.hibernate.utility.Hibernateutil;


public class TestApp {

	public static void main(String[] args) {
		Session session = null;

		try {

			session = Hibernateutil.getSession();
		   //CriteriaSelect criterian = session.createCriteria(Product.class);

		} catch (HibernateException he) {

			he.printStackTrace();

		} finally {

			Hibernateutil.closeSession(session);
			Hibernateutil.closeSessionFactory();
		}

	}

}
