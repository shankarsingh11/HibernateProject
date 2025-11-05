package com.hibernate;

import java.io.IOException;

import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hibernate.entity.InsurancePolicy;
import com.hibernate.utility.Hibernateutil;

public class ClientApp2 {

	public static void main(String[] args) throws IOException, InterruptedException {

		Session session = null;
		Transaction transaction = null;
		boolean flag = false;

		session = Hibernateutil.getSession();

		try {

			transaction = session.beginTransaction();
			InsurancePolicy policy = session.get(InsurancePolicy.class, 1,LockMode.UPGRADE_NOWAIT);
			System.out.println(policy);
			policy.setTenure(35);
			flag = true;

		} catch (HibernateException he) {
			he.printStackTrace();

		} finally {
			
			if(flag) {
				transaction.commit();
				System.out.println("Upadation successfull..");
			}else {
				
				transaction.rollback();
				System.out.println("updation failed..");
			}

			Hibernateutil.closeSession(session);
			Hibernateutil.closeSessionFactory();
		}

	}

}
