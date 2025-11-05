package com.hibernate;

import java.io.FileOutputStream;
import java.io.IOException;

import org.hibernate.HibernateException;
import org.hibernate.Session;

import com.hibernate.entity.JobSeeker;
import com.hibernate.utility.Hibernateutil;

public class SelectRecordApp {

	public static void main(String[] args) throws IOException {

		Session session = null;
		Integer id = 1;

		try {

			session = Hibernateutil.getSession();

			JobSeeker seeker = session.get(JobSeeker.class, id);

			if (session != null) {

				if (seeker != null) {

					System.out.println("JobSeeker Id   : " + seeker.getJsId());
					System.out.println("JobSeeker Name : " + seeker.getJsName());
					System.out.println("JobSeeker Addr : " + seeker.getJsAddr());

					try (FileOutputStream fosImage = new FileOutputStream(
							"C:\\Users\\Public\\Documents\\store\\photo.jpg");
							FileOutputStream fosResume = new FileOutputStream(
									"C:\\Users\\Public\\Documents\\store\\resume.pdf")) {

						fosImage.write(seeker.getPhoto());
						fosResume.write(seeker.getResume());
						System.out.println("Photo and Resume downloaded to ::/store/*** ");

					}

				} else {

					System.out.println("Records not available for this id : " + id);
				}

			}

		} catch (HibernateException he) {
			he.printStackTrace();

		} finally {

			Hibernateutil.closeSession(session);
			Hibernateutil.closeSessionFactory();
		}

	}

}
