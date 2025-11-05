package com.hibernate;

import java.io.IOException;

import org.hibernate.HibernateException;
import org.hibernate.Session;

import com.hibernate.entity.InsurancePolicy;
import com.hibernate.utility.Hibernateutil;

public class SelectRecordApp {

	public static void main(String[] args) throws IOException {

		Session session = null;

		Integer id = 1;

		try {

			session = Hibernateutil.getSession();
			InsurancePolicy policy1 = session.get(InsurancePolicy.class, id);
			System.out.println("1:: " + policy1); // gets from DB put L1-cache
			System.out.println("-----------------");
			InsurancePolicy policy2 = session.get(InsurancePolicy.class, id);
			System.out.println("2:: " + policy2); // gets from DB put L1-cache
			System.out.println("-----------------");

			session.evict(policy1);// remove policy object from L1-cache

			InsurancePolicy policy3 = session.get(InsurancePolicy.class, id);
			System.out.println("3:: " + policy3); // gets from DB put L1-cache
			System.out.println("-----------------");
			InsurancePolicy policy4 = session.get(InsurancePolicy.class, id);
			System.out.println("4:: " + policy4); // gets from DB put L1-cache
			System.out.println("-----------------");
			InsurancePolicy policy5 = session.get(InsurancePolicy.class, 2L);
			System.out.println("5:: " + policy5); // gets from DB put L1-cache
			System.out.println("-----------------");

			session.clear();// remove all objects from cache

			InsurancePolicy policy6 = session.get(InsurancePolicy.class, id);
			System.out.println("6:: " + policy6); // gets from DB put L1-cache
			System.out.println("-----------------");
			InsurancePolicy policy7 = session.get(InsurancePolicy.class, 2L);
			System.out.println("7:: " + policy7); // gets from DB put L1-cache
			System.out.println("-----------------");

		} catch (HibernateException he) {
			he.printStackTrace();

		} finally {

			Hibernateutil.closeSession(session);
			Hibernateutil.closeSessionFactory();
		}

	}

}
