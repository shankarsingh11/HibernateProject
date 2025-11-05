package com.hibernate;

import java.io.IOException;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hibernate.entity.ProgrammerProjId;
import com.hibernate.entity.ProgrammerProjInfo;
import com.hibernate.utility.Hibernateutil;

public class InsertRecordApp {

	public static void main(String[] args) throws IOException {

		Session session = null;
		Transaction transaction = null;
		boolean flag = false;

		try {

			session = Hibernateutil.getSession();

			if (session != null)
				transaction = session.beginTransaction();

			if (transaction != null) {

				ProgrammerProjId projId = new ProgrammerProjId();

				projId.setpId(100);
				projId.setProjId(502);
				
				System.in.read();
				System.out.println(projId);

				ProgrammerProjInfo info = new ProgrammerProjInfo();

				info.setDeptno(10);
				info.setpName("navin");
				info.setProjName("IND");
				info.setId(projId);
				

				session.persist(info);
				flag = true;

			}

		} catch (HibernateException he) {
			he.printStackTrace();

		} finally {

			if (flag) {
				transaction.commit();
				System.out.println("Data insert successfully...");
			} else {
				transaction.rollback();
				System.out.println("Data insertion falied...");
			}

		}
		
		Hibernateutil.closeSession(session);
		Hibernateutil.closeSessionFactory();

	}

}
