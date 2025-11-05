package com.hibernate;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;
import org.hibernate.type.StandardBasicTypes;

import com.hibernate.utility.Hibernateutil;

public class SelectApp2 {

	@SuppressWarnings({ "unchecked", "deprecation" })
	public static void main(String[] args) {
		
		Session session = null;
		try {

			session = Hibernateutil.getSession();
			
			NativeQuery<Object[]> nativeQuery = session.createNativeQuery("SELECT PId,pName,pType FROM INSURANCEPOLICY WHERE TENURE >=:max  AND TENURE <=:min");
		
			// Setting the parameter
			nativeQuery.setParameter("max", 12);
			nativeQuery.setParameter("min", 50);
			
			// Binding the datatype of output parameter
			nativeQuery.addScalar("pId",StandardBasicTypes.INTEGER);
			nativeQuery.addScalar("pName",StandardBasicTypes.STRING);
			nativeQuery.addScalar("pType",StandardBasicTypes.STRING);
			
			// Executing to get result 
			List<Object[]> policies = nativeQuery.getResultList();
			
			// Process the result 

			policies.forEach(row->{
				for(Object obj : row) {
				 System.out.print(obj+ "\t");
				}
			});

		} catch (HibernateException he) {

			he.printStackTrace();

		} finally {

             Hibernateutil.closeSession(session);
             Hibernateutil.closeSessionFactory();
		}
		
	}

}
