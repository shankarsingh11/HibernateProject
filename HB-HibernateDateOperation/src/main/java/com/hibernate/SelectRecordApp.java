package com.hibernate;

import java.io.IOException;

import org.hibernate.HibernateException;
import org.hibernate.Session;

import com.hibernate.entity.PersonInfo;
import com.hibernate.utility.Hibernateutil;

public class SelectRecordApp {

	public static void main(String[] args) throws IOException {

		Session session = null;
		boolean flag = false;
		Integer id = 1;

		try {

			session = Hibernateutil.getSession();

			if (session != null) {

				PersonInfo person = session.get(PersonInfo.class, id);

				if (person != null) {
					System.out.println(person);
				} else
					System.out.println("Record not available for the given id : " + id);

			}

		} catch (HibernateException he) {
			he.printStackTrace();

		} finally {

			Hibernateutil.closeSession(session);
			Hibernateutil.closeSessionFactory();
		}

	}

}
