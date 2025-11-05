
package com.hibernate.dao;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.MutationQuery;
import com.hibernate.utility.Hibernateutil;

public class InsurancePolicyDaoImpl implements InsurancePolicyDao {
	
	/*
	 * private static final String HQL_TRANSFER_POLICIES =
	 * "INSERT INTO PremiumInsurancePolicy (pId, pName, pType, tenure)" +
	 * "SELECT p.pId, p.pName, p.pType, p.tenure FROM InsurancePolicy p WHERE tenure>=:min"
	 * ;
	 */
	
	@Override
	public String transferPolicies(int minTenure) {

		Session session = null;
		Transaction transaction = null;
		MutationQuery transferQuery = null;
		int rowTransfered = 0;
		String msg = "";

		boolean flag = false;

		try {

			session = Hibernateutil.getSession();
			transaction = session.beginTransaction();

			// HQL INSERT INTO SELECT query
			//transferQuery = session.createMutationQuery(HQL_TRANSFER_POLICIES);
			
			transferQuery = session.createNamedMutationQuery("HQL_TRANSFER_POLICIES");
			
			transferQuery.setParameter("min", minTenure);

			rowTransfered = transferQuery.executeUpdate();
			flag = true;

		} catch (HibernateException he) {

			he.printStackTrace();
			flag = false;

		} finally {

			if (flag) {

				transaction.commit();
				msg = "No of s transfered is :: " + rowTransfered;

			} else {

				transaction.rollback();
				msg = "Records not copied into table : ";

			}

		}

		return msg;
	}

}
