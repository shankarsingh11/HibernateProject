package com.hibernate;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;
import org.hibernate.type.StandardBasicTypes;

import com.hibernate.utility.Hibernateutil;

public class SelectApp {

	@SuppressWarnings({ "unchecked", "deprecation" })
	public static void main(String[] args) {
		
		Session session = null;
		try {

			session = Hibernateutil.getSession();
			
			NativeQuery<Object[]> nativeQuery = session.createNativeQuery("Select * From InsurancePolicy Where tenure > ? and tenure < ?");
		
			// Setting the parameter
			nativeQuery.setParameter(1, 12);
			nativeQuery.setParameter(2, 50);
			
			// Executing to get result 
			List<Object[]> policies = nativeQuery.getResultList();
			
			// P// Binding the datatype of output parameter
			nativeQuery.addScalar("pId",StandardBasicTypes.INTEGER);
			nativeQuery.addScalar("pName",StandardBasicTypes.STRING);
			nativeQuery.addScalar("pType",StandardBasicTypes.STRING);
			//nativeQuery.addScalar("tenure",StandardBasicTypes.STRING);// Binding the datatype of output parameter
			nativeQuery.addScalar("pId",StandardBasicTypes.INTEGER);
			nativeQuery.addScalar("pName",StandardBasicTypes.STRING);
			nativeQuery.addScalar("pType",StandardBasicTypes.STRING);
			//nativeQuery.addScalar("tenure",StandardBasicTypes.STRING);rocess the result 
			System.out.println("PID\tPNAME\tPTYPE\tTENURE");
			policies.forEach(row->{
				
				for(Object obj : row) {
				   System.out.print(obj +"\t");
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
