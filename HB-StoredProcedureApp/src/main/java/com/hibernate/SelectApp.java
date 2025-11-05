package com.hibernate;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.procedure.ProcedureCall;

import com.hibernate.entity.Product;
import com.hibernate.utility.Hibernateutil;

import jakarta.persistence.ParameterMode;

/*
  CREATE DEFINER=`root`@`localhost` PROCEDURE `P_Get_Product_By_Name`(IN name1 varchar(50),IN name2 varchar(50),IN name2 varchar(50))
  
BEGIN
  select pid , pname, price,qty 
                            from product 
                                        where pname 
                                                    IN (name1,name2,name3);
END 
   
   */

public class SelectApp {

	@SuppressWarnings("unchecked")
	public static void main(String[] args) {

		Session session = null;
		try {

			session = Hibernateutil.getSession();

			String product1 = "fissort";
			String product2 = "tissort";
			String product3 = "fastruck";

			// Creating ProcedureCall Object
			ProcedureCall procedureCall = session.createStoredProcedureCall("P_Get_Product_By_Name", Product.class);

			// Register the first parameter as an IN parameter of type String
			procedureCall.registerParameter(1, String.class, ParameterMode.IN);
			procedureCall.registerParameter(2, String.class, ParameterMode.IN);
			procedureCall.registerParameter(3, String.class, ParameterMode.IN);

			// Bind the value for the parameter
			procedureCall.setParameter(1, product1);
			procedureCall.setParameter(2, product2);
			procedureCall.setParameter(3, product3);

			// Execute the result
			List<Product> result = procedureCall.getResultList();
			// Process the result
			result.forEach(System.out::println);

		} catch (HibernateException he) {
			he.printStackTrace();

		} finally {

			Hibernateutil.closeSession(session);
			Hibernateutil.closeSessionFactory();
		}

	}

}
