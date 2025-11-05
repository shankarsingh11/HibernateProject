package com.hibernate;

import java.io.FileInputStream;
import java.io.IOException;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hibernate.entity.JobSeeker;
import com.hibernate.utility.Hibernateutil;

public class InsertRecordApp {

	public static void main(String[] args) throws IOException {

		Session session = null;
		Transaction transaction = null;
		boolean flag = false;

		byte[] photo = null;
		byte[] resume = null;

		// Logic for copying the resume data to binary array

		try (FileInputStream fis = new FileInputStream("C:\\Users\\shank\\OneDrive\\Pictures\\MyPhoto.jpg")) {

			photo = new byte[fis.available()];

			fis.read(photo);

		}

		// Logic for copying the resume data to binary array
		try (FileInputStream fis = new FileInputStream("D:\\\\Resume\\\\Shankar Singh Resume .pdf")) {

			resume = new byte[fis.available()];
			fis.read(resume);

		}

		try {

			session = Hibernateutil.getSession();

			if (session != null)
				transaction = session.beginTransaction();

			if (transaction != null) {

				JobSeeker js = new JobSeeker();
				js.setJsName("Shankar Singh");
				js.setJsAddr("Noida");
				js.setPhoto(photo);
				js.setResume(resume);
				session.persist(js);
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

			Hibernateutil.closeSession(session);
			Hibernateutil.closeSessionFactory();

		}

	}

}
