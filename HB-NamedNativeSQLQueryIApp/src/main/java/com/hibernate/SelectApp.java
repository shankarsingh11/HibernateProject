package com.hibernate;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

import com.hibernate.utility.Hibernateutil;

public class SelectApp {

	@SuppressWarnings({ "unchecked", "deprecation"})
	public static void main(String[] args) {

		Session session = null;
		try {

			session = Hibernateutil.getSession();

			NativeQuery<Object[]> nativeQuery = session.getNamedNativeQuery("GET_ALL_POLICIES");

			// set parameter
			nativeQuery.setParameter(1, "yearly");

			List<Object[]> result = nativeQuery.getResultList();

			// process the result
			System.out.println("PID\tPNAME\t\tPTYPE\tTENURE");
			result.forEach(row -> {

				for (Object obj : row) {
					System.out.print(obj + "\t");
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
