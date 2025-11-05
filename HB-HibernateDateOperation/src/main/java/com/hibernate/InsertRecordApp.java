package com.hibernate;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hibernate.entity.PersonInfo;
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

				PersonInfo info = new PersonInfo();

				info.setPname("sachin");
				info.setDob(LocalDate.of(2025, 10, 12));
				info.setDom(LocalDateTime.of(2025, 10, 12, 1, 30));
				info.setDoj(LocalTime.of(2, 20));
				session.persist(info);
				System.in.read();
				System.out.println(info);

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
