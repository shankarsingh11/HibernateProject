package com.hibernate;

import java.io.IOException;

import org.hibernate.HibernateException;
import org.hibernate.Session;

import com.hibernate.entity.ProgrammerProjId;
import com.hibernate.entity.ProgrammerProjInfo;
import com.hibernate.utility.Hibernateutil;

public class SelectRecordApp {

	public static void main(String[] args) throws IOException {

		Session session = null;
		boolean flag = false;

		try {

			session = Hibernateutil.getSession();

			if (session != null) {
				
				ProgrammerProjId id = new ProgrammerProjId();
				
				id.setpId(100);
				id.setProjId(503);
				
				ProgrammerProjInfo info = session.get(ProgrammerProjInfo.class, id);
				
				if(info!=null)
				{
					System.out.println(info);
				}else {
					System.out.println("Record not available for the given id.." + id);
				}
				
			}

		} catch (HibernateException he) {
			he.printStackTrace();

		}

		Hibernateutil.closeSession(session);
		Hibernateutil.closeSessionFactory();

	}

}
