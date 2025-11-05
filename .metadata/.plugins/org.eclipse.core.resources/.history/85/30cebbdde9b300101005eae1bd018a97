package com.hibernate;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.procedure.ProcedureCall;

import com.hibernate.utility.Hibernateutil;

import jakarta.persistence.ParameterMode;

/*
 
 CREATE DEFINER=`root`@`localhost` PROCEDURE `P_Get_Product_Details_By_Id`(IN id int,OUT NAME varchar(50),OUT price int,OUT qty int)
BEGIN
  select pname,price,qty into NAME,price,qnt 
                    from product 
                           where pid = id;
END
   
   */

public class SelectApp2 {

	public static void main(String[] args) {

		Session session = null;
		try {

			session = Hibernateutil.getSession();

			Integer id = 2;
			// Creating ProcedureCall Object
			ProcedureCall procedureCall = session.createStoredProcedureCall("P_Get_Product_Details_By_Id");

			// Register the first parameter as an IN parameter of type String
			procedureCall.registerParameter(1, Integer.class, ParameterMode.IN);
			procedureCall.registerParameter(2, String.class, ParameterMode.OUT);
			procedureCall.registerParameter(3, Integer.class, ParameterMode.OUT);
			procedureCall.registerParameter(4, Integer.class, ParameterMode.OUT);

			// Bind the value for the parameter
			procedureCall.setParameter(1, id);

			procedureCall.getOutputs();

			// Execute the result
			String name = (String) procedureCall.getOutputParameterValue(2);
			Integer price = (Integer) procedureCall.getOutputParameterValue(3);
			Integer qty = (Integer) procedureCall.getOutputParameterValue(4);

			// Process the result
			System.out.println("PID\tNAME\t\tPRICE\tQTY");
			System.out.println(id + "\t" + name + "\t\t" + price + "\t" + qty);

		} catch (HibernateException he) {
			he.printStackTrace();

		} finally {
			Hibernateutil.closeSession(session);
			Hibernateutil.closeSessionFactory();
		}

	}

}
