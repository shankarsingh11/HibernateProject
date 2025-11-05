package com.hibernate;


import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.Query;

import com.hibernate.entity.InsurancePolicy;
import com.hibernate.utility.Hibernateutil;

public class SelectQueryApp {

	public static void main(String[] args) {
		Session session = null;

		try {

			session = Hibernateutil.getSession();
			
			Query<InsurancePolicy> query = session.createQuery("FROM InsurancePolicy",InsurancePolicy.class);
			
			
			//Pagination Setting 
			query.setFirstResult(6);
			query.setMaxResults(3);
			
			
			List<InsurancePolicy> details = query.list();
			
			details.forEach(System.out::println);

		} catch (HibernateException he) {

			he.printStackTrace();

		} finally {

			Hibernateutil.closeSession(session);
			Hibernateutil.closeSessionFactory();
		}

	}

}
