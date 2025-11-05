package com.hibernate.service;

import java.io.IOException;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hibernate.entity.Student;
import com.hibernate.utility.Hibernateutil;

public class CrudOperation {

	private static Session session = null;
	private static Transaction transaction = null;
	static boolean flag = false;

	// perform insert operation
	public static void persist() throws IOException {


		try {

			session = Hibernateutil.getSession();

			if (session != null)
				transaction = session.beginTransaction();

			if (transaction != null) {
				Student student = new Student();
				student.setSname("deep");
				student.setSage(18);
				student.setSaddress("bangalore");
				session.persist(student);// insert operation
				flag = true;

			}

		} catch (HibernateException he) {
			he.printStackTrace();
		} finally {

			if (flag) {

				System.in.read();
				transaction.commit();
				System.out.println(" data insert successfully..");

			} else {
				transaction.rollback();
				System.out.println("data insertion failed");
			}

		}

		Hibernateutil.closeSession(session);

	}

	// perform read operation
	public static void get() throws IOException {

		int id = 1;

		try {

			session = Hibernateutil.getSession();
			transaction = session.beginTransaction();

			Student student = session.get(Student.class, id);

			if (transaction != null) {
				if (student != null) {
					System.out.println(student);
					flag = true;
				} else {
					System.out.println("Record not availabe for the given id :: " + id);
				}
			}

		} catch (HibernateException he) {
			he.printStackTrace();
		} finally {

			if (flag) {

				System.in.read();
				transaction.commit();
				System.out.println(" data read successfully..");

			} else {
				transaction.rollback();
				System.out.println("data read failed");
			}

		}

		Hibernateutil.closeSession(session);

	}

	// perform update operation
	public static void merge() throws IOException {

		int id = 1;

		try {

			session = Hibernateutil.getSession();
			transaction = session.beginTransaction();

			Student student = session.get(Student.class, id);

			if (transaction != null) {
				if (student != null) {
					System.out.println(student);

					student.setSname("Mohit Singh");
					student.setSage(40);
					session.merge(student);
					flag = true;
				} else {
					System.out.println("Record not availabe for the given id :: " + id);
				}
			}

		} catch (HibernateException he) {
			he.printStackTrace();
		} finally {

			if (flag) {
				transaction.commit();
				System.out.println(" records updated successfully..");
			} else {
				transaction.rollback();
				System.out.println("records updation failed");
			}

		}

		Hibernateutil.closeSession(session);

	}

	// perform operation delete
	public static void remove() throws IOException {

		int id = 3;

		try {

			session = Hibernateutil.getSession();
			transaction = session.beginTransaction();

			Student student = session.get(Student.class, id);

			if (transaction != null) {
				if (student != null) {
					System.out.println(student);
					System.in.read();
					session.remove(student);
					flag = true;
				} else {
					System.out.println("Record not availabe for the given id :: " + id);
				}
			}

		} catch (HibernateException he) {
			he.printStackTrace();
		} finally {

			if (flag) {
				System.out.println(" data delete successfully..");
				transaction.commit();
			} else {
				transaction.rollback();
				System.out.println("data deletion failed");
			}

		}
		
		Hibernateutil.closeSession(session);

	}

}
