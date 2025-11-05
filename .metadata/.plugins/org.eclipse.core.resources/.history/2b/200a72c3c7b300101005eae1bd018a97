package com.hibernate;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

import com.hibernate.entity.InsurancePolicy;
import com.hibernate.utility.Hibernateutil;

public class SelectApp4 {

	@SuppressWarnings({ "unchecked", "deprecation" })
	public static void main(String[] args) {

		Session session = null;
		try {

			session = Hibernateutil.getSession();

			NativeQuery<InsurancePolicy> nativeQuery = session
					.createNativeQuery("Select * From InsurancePolicy Where tenure > ? and tenure < ?");

			// Setting the parameter
			nativeQuery.setParameter(1, 12);
			nativeQuery.setParameter(2, 50);

			// Binding the object to Entity class
			nativeQuery.addEntity(InsurancePolicy.class);

			// Executing to get result
			List<InsurancePolicy> policies = nativeQuery.getResultList();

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
