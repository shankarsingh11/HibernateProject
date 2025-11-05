package com.hibernate;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.NativeQuery;

import com.hibernate.utility.Hibernateutil;

public class InsertApp {

	@SuppressWarnings({ "rawtypes", "deprecation" })
	public static void main(String[] args) {

		Session session = null;
		Transaction transaction = null;
		boolean flag = false;
		int rowAffected = 0;
		try {

			session = Hibernateutil.getSession();
			transaction = session.beginTransaction();

			NativeQuery nativeQuery = session.createNativeQuery("insert into insurancepolicy(pName,pType,tenure) values(?,?,?)");

			// Setting the parameter
			nativeQuery.setParameter(1, "Janadhan yojna");
			nativeQuery.setParameter(2, "yearly");
			nativeQuery.setParameter(3, 24);
			
			rowAffected = nativeQuery.executeUpdate();
			flag = true;
           
		} catch (HibernateException he) {

			he.printStackTrace();
			flag = false;

		} finally {
			
			if(flag) {
				transaction.commit();
				System.out.println("Record inserted::.. " + rowAffected);
			}else {
				transaction.rollback();
				System.out.println("Record not insertion failed...");
			}

			Hibernateutil.closeSession(session);
			Hibernateutil.closeSessionFactory();
		}

	}

}
