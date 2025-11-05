package com.hibernate.service;

import java.io.IOException;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.hibernate.entity.Employee;
import com.hibernate.utility.HibernateUtil;

public class CrudOperation {

	public static SessionFactory sessionFactory = null;
	public static Session session = null;
	public static Transaction transaction = null;

	public static void insertData() throws IOException {

		boolean flag = false;

		try {

			sessionFactory = HibernateUtil.getSessionFactory();
			session = sessionFactory.openSession();

			if (session != null)
				transaction = session.beginTransaction();

			if (transaction != null) {
				Employee employee = new Employee();
				employee.setId(4);
				employee.setFirstName("Shankar");
				employee.setLastName("Singh");
				employee.setContactNo("9560582622");
				employee.setDob("20/11/2002");
				employee.setGender("Male");
				employee.setEmailId("singhshankar@gmail.com");
				employee.setDepartment("Development");
				employee.setDesignation("Backend Developer");
				employee.setDateofJoining("15/09/2025");
				employee.setStatus("Active");
				employee.setSalary(15000);
				employee.setAddress("Sector-63,Noida");

				// insert data
				session.persist(employee);

				flag = true;

			}

		} catch (HibernateException e) {

			System.out.println("Error occurs");
			e.printStackTrace();

		} finally {

			if (flag) {
				transaction.commit();
				System.out.println("Object data inserted successfully...");
			} else {

				transaction.rollback();
				System.out.println("Object data insertion failed...");
			}

		}

		System.in.read();
		HibernateUtil.closeSession();
		System.out.println("Session closed...");

	}

	public static void readData() throws IOException {
		int id = 1;
		boolean flag = false;

		try {

			sessionFactory = HibernateUtil.getSessionFactory();
			session = sessionFactory.openSession();

			if (session != null)
				transaction = session.beginTransaction();

			Employee employee = session.get(Employee.class, id);

			if (transaction != null) {
				
				if(employee!= null)
				{
				employee.getId();
				employee.getFirstName();
				employee.getLastName();
				employee.getContactNo();
				employee.getDob();
				employee.getGender();
				employee.getEmailId();
				employee.getDepartment();
				employee.getDesignation();
				employee.getDateofJoining();
				employee.getStatus();
				employee.getSalary();
				employee.getAddress();
				employee.toString();
				flag = true;
				}else {
					System.out.println("Record not available for this given id :: "+ id);
				}
			}

		} catch (HibernateException e) {

			System.out.println("Error occurs");
			e.printStackTrace();

		} finally {

			if (flag) {
				transaction.commit();
				System.out.println(" data read successfully...");
			} else {

				transaction.rollback();
				System.out.println("data read failed...");
			}

		}

		System.in.read();
		HibernateUtil.closeSession();
		System.out.println("Session closed...");

	}

	public static void updateData() throws IOException {
		int id = 1;
		boolean flag = false;

		try {

			sessionFactory = HibernateUtil.getSessionFactory();
			session = sessionFactory.openSession();

			if (session != null)
				transaction = session.beginTransaction();

			Employee employee = session.get(Employee.class, id);

			if (transaction != null) {

				if (employee != null) {
					employee.setDesignation("FullStack Developer");
					employee.setStatus("Inactive");
					employee.setSalary(30000);

					// update data
					session.merge(employee);
					flag = true;

				} else {

					System.out.println("Object not updated" + id);

				}

			}

		} catch (HibernateException e) {

			System.out.println("Error occurs");
			e.printStackTrace();

		} finally {

			if (flag) {
				transaction.commit();
				System.out.println("Object data updated successfully..." + id);
			} else {

				transaction.rollback();
				System.out.println("Object data updation failed...");
			}

		}

		System.in.read();
		HibernateUtil.closeSession();
		System.out.println("Session closed...");

	}

	public static void deleteData() throws IOException {
		int id = 4;
		boolean flag = false;

		try {

			sessionFactory = HibernateUtil.getSessionFactory();
			session = sessionFactory.openSession();

			if (session != null)
				transaction = session.beginTransaction();

			Employee employee = session.get(Employee.class, id);

			if (transaction != null) {

				if (employee != null) {
					// delete data
					session.remove(employee);
					flag = true;
				} else {
					System.out.println("data not available for given id :: " + id);
				}

			}

		} catch (HibernateException e) {

			System.out.println("Error occurs");
			e.printStackTrace();

		} finally {

			if (flag) {
				transaction.commit();
				System.out.println("Object data deleted successfully...");
			} else {

				transaction.rollback();
				System.out.println("Object data deletion failed...");
			}

		}

		System.in.read();
		HibernateUtil.closeSession();
		System.out.println("Session closed...");

	}

}
