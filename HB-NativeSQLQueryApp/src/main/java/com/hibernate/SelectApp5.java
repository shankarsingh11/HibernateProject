package com.hibernate;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

import com.hibernate.utility.Hibernateutil;

public class SelectApp5 {

	@SuppressWarnings({ "unchecked", "deprecation" })
	public static void main(String[] args) {

		Session session = null;
		try {

			session = Hibernateutil.getSession();

			NativeQuery<String> nativeQuery = session
					.createNativeQuery("Select pName From InsurancePolicy Where tenure > ? and tenure < ?");

			// Setting the parameter
			nativeQuery.setParameter(1, 12);
			nativeQuery.setParameter(2, 50);
			
			// Executing to get result
			List<String> policies = nativeQuery.getResultList();

			// process the result
           policies.forEach(System.out::println);
           
		} catch (HibernateException he) {

			he.printStackTrace();

		} finally {

			Hibernateutil.closeSession(session);
			Hibernateutil.closeSessionFactory();
		}

	}

}
